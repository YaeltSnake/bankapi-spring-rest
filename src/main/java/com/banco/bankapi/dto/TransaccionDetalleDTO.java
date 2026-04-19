package com.banco.bankapi.dto;

public class TransaccionDetalleDTO {
    private final double monto;
    private final String tipo;
    private final int cuentaIdOrigen;
    private final int cuentaIdDestino;

    public TransaccionDetalleDTO(double monto, String tipo, int cuentaIdOrigen, int cuentaIdDestino){
        this.monto = monto;
        this.tipo = tipo;
        this.cuentaIdOrigen = cuentaIdOrigen;
        this.cuentaIdDestino = cuentaIdDestino;
    }

    // Getters
    public double getMonto() {
        return this.monto;
    }

    public String getTipo() {
        return this.tipo;
    }

    public int getCuentaIdOrigen() {
        return this.cuentaIdOrigen;
    }

    public int getCuentaIdDestino() {
        return this.cuentaIdDestino;
    }
}
