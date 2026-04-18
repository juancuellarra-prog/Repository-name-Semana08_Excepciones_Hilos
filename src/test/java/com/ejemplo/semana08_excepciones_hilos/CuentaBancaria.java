package com.ejemplo.semana08_excepciones_hilos;

public class CuentaBancaria {

    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized void depositar(double monto) {
        saldo += monto;
        System.out.println(Thread.currentThread().getName() +
                " depositó: " + monto + " | Saldo actual: " + saldo);
    }

    public synchronized void retirar(double monto) throws SaldoInsuficienteException {

        System.out.println(Thread.currentThread().getName() +
                " intenta retirar: " + monto);

        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Saldo actual: " + saldo);
        }

        saldo -= monto;

        System.out.println(Thread.currentThread().getName() +
                " retiró: " + monto + " | Saldo restante: " + saldo);
    }

    public double getSaldo() {
        return saldo;
    }
}