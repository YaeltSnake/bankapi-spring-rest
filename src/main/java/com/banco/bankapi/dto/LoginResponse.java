package com.banco.bankapi.dto;

public class LoginResponse {
    private String nombre;
    private String mensaje;

    public LoginResponse(String nombre, String mensaje) {
        this.nombre = nombre;
        this.mensaje = mensaje;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getMensaje() {
        return this.mensaje;
    }

}
