package com.banco.bankapi.dto;

public class UsuarioDetalleDTO {
    private final int id;
    private final String name;

    public UsuarioDetalleDTO(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
