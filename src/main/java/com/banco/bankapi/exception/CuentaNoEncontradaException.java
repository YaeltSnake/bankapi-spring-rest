package com.banco.bankapi.exception;

public class CuentaNoEncontradaException extends RuntimeException {
  public CuentaNoEncontradaException(String message) {
      super(message);
  }
}
