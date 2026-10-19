import clases.CuentaBancaria;

public class Main {

    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria("Mario");
        CuentaBancaria cuenta2 = new CuentaBancaria("Rafael");

        cuenta1.ingresar(500);
        cuenta2.ingresar(300);

        cuenta1.retirar(150);
        cuenta2.retirar(1000);

        cuenta1.ingresar(-200);

        cuenta1.consularSaldo();
        cuenta2.consularSaldo();

    }
}
