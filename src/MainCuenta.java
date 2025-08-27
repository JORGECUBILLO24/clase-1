import models.CuentaBancaria;

public class MainCuenta {
    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria("Jorge", 1000);


        cuenta.mostrarInfo();
        cuenta.depositar(500);
        cuenta.retirar(200);
        cuenta.mostrarInfo();
    }
}

