package com.miempresa.app.dao;

import com.miempresa.app.model.*;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class UsuarioDAO {
    public UsuarioDAO() throws SQLException {
        try (Connection c = DataSource.getConnection();
             Statement s = c.createStatement()) {
            s.execute("CREATE TABLE perfil("
              + "id IDENTITY PRIMARY KEY, descripcion VARCHAR(100), nivel INT)");
            s.execute("CREATE TABLE usuario("
              + "id IDENTITY PRIMARY KEY, nombre VARCHAR(100), correo VARCHAR(100), "
              + "fecha DATE, perfil_id BIGINT, "
              + "FOREIGN KEY(perfil_id) REFERENCES perfil(id))");
        }
    }

    public Usuario guardar(Usuario u) throws SQLException {
        try (Connection c = DataSource.getConnection()) {
            // Perfil
            PreparedStatement p1 = c.prepareStatement(
              "INSERT INTO perfil(descripcion,nivel) VALUES(?,?)",
              Statement.RETURN_GENERATED_KEYS);
            p1.setString(1, u.getPerfil().getDescripcion());
            p1.setInt(2, u.getPerfil().getNivelAcceso());
            p1.executeUpdate();
            ResultSet r1 = p1.getGeneratedKeys(); r1.next();
            long pid = r1.getLong(1);
            u.getPerfil().setId(pid);
            r1.close(); p1.close();

            // Usuario
            PreparedStatement p2 = c.prepareStatement(
              "INSERT INTO usuario(nombre,correo,fecha,perfil_id) VALUES(?,?,?,?)",
              Statement.RETURN_GENERATED_KEYS);
            p2.setString(1, u.getNombre());
            p2.setString(2, u.getCorreo());
            p2.setDate(3, Date.valueOf(u.getFechaRegistro()));
            p2.setLong(4, pid);
            p2.executeUpdate();
            ResultSet r2 = p2.getGeneratedKeys(); r2.next();
            u.setId(r2.getLong(1));
            r2.close(); p2.close();

            return u;
        }
    }

    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        try (Connection c = DataSource.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(
               "SELECT u.id,u.nombre,u.correo,u.fecha,"
             + "p.id,p.descripcion,p.nivel "
             + "FROM usuario u JOIN perfil p ON u.perfil_id=p.id")) {
            while (rs.next()) {
                Perfil p = new Perfil();
                p.setId(rs.getLong(5));
                p.setDescripcion(rs.getString(6));
                p.setNivelAcceso(rs.getInt(7));

                Usuario u = new Usuario();
                u.setId(rs.getLong(1));
                u.setNombre(rs.getString(2));
                u.setCorreo(rs.getString(3));
                u.setFechaRegistro(rs.getDate(4).toLocalDate());
                u.setPerfil(p);

                lista.add(u);
            }
        }
        return lista;
    }
}
