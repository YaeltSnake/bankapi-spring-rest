package com.banco.bankapi.controller.request;

import jakarta.validation.constraints.NotNull;

public class CrearCuentaRequest {

    @NotNull
    private Integer usuarioId;

    public @NotNull Integer getUsuarioId() {
        return this.usuarioId;
    }

    public void setUsuarioId(@NotNull Integer usuarioId) {
        this.usuarioId = usuarioId;
    }
}
