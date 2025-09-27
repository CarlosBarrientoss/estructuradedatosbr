package com.miempresa.app.controller;

import com.miempresa.app.dao.UsuarioDAO;
import com.miempresa.app.model.*;
import com.miempresa.app.view.UsuarioView;

import java.awt.event.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioController {
    private UsuarioView view;
    private UsuarioDAO dao;

    public UsuarioController(UsuarioView v, UsuarioDAO d) {
        this.view = v;
        this.dao   = d;
        initController();
    }

    private void initController() {
        view.btnGuardar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                guardarUsuario();
            }
        });
        view.btnListar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                listarUsuarios();
            }
        });
    }

    private void guardarUsuario() {
        try {
            Perfil p = new Perfil(
              view.txtPerfil.getText(),
              Integer.parseInt(view.txtNivel.getText())
            );
            Usuario u = new Usuario(
              view.txtNombre.getText(),
              view.txtCorreo.getText(),
              LocalDate.now(),
              p
            );
            dao.guardar(u);
            JOptionPane.showMessageDialog(view,
              "Usuario guardado con ID " + u.getId());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view,
              "Error: " + ex.getMessage());
        }
    }

    private void listarUsuarios() {
        try {
            List<Usuario> lista = dao.listar();
            view.area.setText("");
            for (Usuario u : lista) {
                view.area.append(
                  String.format("ID=%d, %s, %s, %s → %s (nivel %d)%n",
                    u.getId(), u.getNombre(),
                    u.getCorreo(), u.getFechaRegistro(),
                    u.getPerfil().getDescripcion(),
                    u.getPerfil().getNivelAcceso())
                );
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view,
              "Error al listar: " + ex.getMessage());
        }
    }
}
