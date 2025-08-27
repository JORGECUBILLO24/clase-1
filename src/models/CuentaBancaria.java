package models;

public class CuentaBancaria {
    private String titular;
    private double saldo;


    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }


    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito de " + cantidad + " realizado. Nuevo saldo: " + saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.");
        }
    }


    public void retirar(double cantidad) {
        if (cantidad > 0) {
            if (cantidad <= saldo) {
                saldo -= cantidad;
                System.out.println("Retiro de " + cantidad + " realizado. Nuevo saldo: " + saldo);
            } else {
                System.out.println("Fondos insuficientes.");
            }
        } else {
            System.out.println("La cantidad a retirar debe ser positiva.");
        }
    }

    // Método para consultar saldo
    public double getSaldo() {
        return saldo;
    }

    // Método para obtener el titular
    public String getTitular() {
        return titular;
    }

    // Método para mostrar información completa
    public void mostrarInfo() {
        System.out.println("Titular: " + titular + ", Saldo: " + saldo);
    }
}
