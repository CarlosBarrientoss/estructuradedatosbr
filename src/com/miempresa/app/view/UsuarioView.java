package com.miempresa.app.view;

import javax.swing.*;
import java.awt.*;

public class UsuarioView extends JFrame {
    public JTextField txtNombre = new JTextField(20);
    public JTextField txtCorreo = new JTextField(20);
    public JTextField txtPerfil = new JTextField(20);
    public JTextField txtNivel  = new JTextField(5);
    public JTextArea  area      = new JTextArea(10,40);
    public JButton btnGuardar   = new JButton("Guardar");
    public JButton btnListar    = new JButton("Listar");

    public UsuarioView() {
        super("Gestión de Usuarios MVC");
        JPanel form = new JPanel(new GridLayout(5,2,5,5));
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Correo:")); form.add(txtCorreo);
        form.add(new JLabel("Perfil:")); form.add(txtPerfil);
        form.add(new JLabel("Nivel:"));  form.add(txtNivel);
        form.add(btnGuardar);            form.add(btnListar);

        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);

        this.setLayout(new BorderLayout(10,10));
        this.add(form, BorderLayout.NORTH);
        this.add(scroll, BorderLayout.CENTER);
        this.pack();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
    }
}
