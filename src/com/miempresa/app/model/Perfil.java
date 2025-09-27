
package com.miempresa.app.model;

public class Perfil {
    
    private Long id;
    private String descripcion;
    private int nivelAcceso;

    public Perfil() {}
    public Perfil(String descripcion, int nivelAcceso) {
        this.descripcion = descripcion;
        this.nivelAcceso = nivelAcceso;
    }
    
    
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getNivelAcceso() {
        return nivelAcceso;
    }

    public void setNivelAcceso(int nivelAcceso) {
        this.nivelAcceso = nivelAcceso;
    }
    
}
