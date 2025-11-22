package com.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class usuario {

    @Id
    @Collumn(lenght = 50, nullable = false, unique = true)
    private String nomedeusuario;

    @Collumn(nullable = false)
    private String senha;

    @Collumn(nullable = false)
    private String nivel;

    public String getNomedeusuario() {
        return nomedeusuario;
    }

    public void setNomedeusuario(String nomedeusuario) {
        this.nomedeusuario = nomedeusuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    

}
