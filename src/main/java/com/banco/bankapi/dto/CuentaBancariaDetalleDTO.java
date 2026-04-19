package com.banco.bankapi.dto;

public class CuentaBancariaDetalleDTO {
    private final String nombre;
    private final Integer cuentaId;
    private final double saldo;

    public CuentaBancariaDetalleDTO(String nombre, Integer cuentaId, double saldo) {
        this.nombre = nombre;
        this.cuentaId = cuentaId;
        this.saldo = saldo;
    }

    // Getters

    public String getNombre() {
        return this.nombre;
    }

    public Integer getCuentaId() {
        return this.cuentaId;
    }

    public double getSaldo() {
        return this.saldo;
    }
}
