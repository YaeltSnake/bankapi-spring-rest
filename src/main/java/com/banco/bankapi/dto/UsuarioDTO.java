package com.banco.bankapi.dto;

public class UsuarioDTO {
    private final String name;

    public UsuarioDTO(String name) {
        this.name = name;
    }

    // Getters
    public String getName() {
        return this.name;
    }

}
