package com.banco.bankapi.dto;

public class CuentaBancariaDTO {
    private final String nombre;
    private final int cuentaId;

    public CuentaBancariaDTO(String nombre, int cuentaId) {
        this.nombre = nombre;
        this.cuentaId = cuentaId;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getCuentaId() {
        return this.cuentaId;
    }
}
