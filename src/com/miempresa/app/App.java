package com.miempresa.app;

import com.miempresa.app.view.UsuarioView;
import com.miempresa.app.dao.UsuarioDAO;
import com.miempresa.app.controller.UsuarioController;

public class App {
    public static void main(String[] args) {
        try {
            UsuarioDAO dao   = new UsuarioDAO();
            UsuarioView view = new UsuarioView();
            new UsuarioController(view, dao);
            view.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

