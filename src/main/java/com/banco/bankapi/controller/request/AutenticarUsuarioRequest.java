package com.banco.bankapi.controller.request;

import jakarta.validation.constraints.NotNull;

public class AutenticarUsuarioRequest {
    @NotNull(message = "El nombre de debe ser obligatorio")
    private String nombre;
    @NotNull(message = "La contraseña debe de ser obligatoria")
    private String password;

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
