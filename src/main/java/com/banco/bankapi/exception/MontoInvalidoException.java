package com.banco.bankapi.exception;

public class MontoInvalidoException extends RuntimeException{

    public MontoInvalidoException(String mensaje){
        super(mensaje);
    }
}
