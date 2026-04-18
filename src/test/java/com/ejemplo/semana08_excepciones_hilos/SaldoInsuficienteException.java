package com.ejemplo.semana08_excepciones_hilos;

public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}