package com.banco.bankapi.error;

import java.util.List;

public class ErrorResponse {
    private String error;
    private List<String> detalles;

    public ErrorResponse(String error, List<String> detalles) {
        this.error = error;
        this.detalles = detalles;
    }

    // Getters
    public String getError() {
        return error;
    }

    public List<String> getDetalles() {
        return detalles;
    }
}
