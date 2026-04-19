package com.banco.bankapi.controller.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class DepositoRequest {

    @NotNull
    private Integer cuentaId;

    @NotNull
    @Positive(message = "El monto debe ser mayor a 0")
    private Double monto;


    // Getters y Setters
    public int getCuentaId(){
        return this.cuentaId;
    }
    public void setCuentaId(int cuentaId){
        this.cuentaId = cuentaId;
    }
    public double getMonto(){
        return this.monto;
    }
    public void setMonto(double monto){
        this.monto = monto;
    }
}
