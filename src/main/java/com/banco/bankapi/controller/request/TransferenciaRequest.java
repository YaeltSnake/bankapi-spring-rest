package com.banco.bankapi.controller.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TransferenciaRequest {

    @NotNull
    private Integer idOrigen;
    @NotNull
    private Integer idDestino;
    @NotNull
    @Positive(message = "El monto debe de ser mayor a 0")
    private Double monto;

    // Getters y Setters
    public int getIdOrigen() {
        return idOrigen;
    }

    public void setIdOrigen(int idOrigen) {
        this.idOrigen = idOrigen;
    }

    public int getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(int idDestino) {
        this.idDestino = idDestino;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
