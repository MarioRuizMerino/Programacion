package clases;

public class CuentaBancaria {

    private String titular;
    private float saldo;

    public CuentaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0f;
    }

    public void ingresar(int dinero){
        if (dinero > 0){
            this.saldo += dinero;
        } else {
            System.out.println("No puedes ingresar dinero negativo");
        }
    }

    public void retirar(int dinero){
        if (saldo >= dinero) {
            this.saldo -= dinero;
        } else {
            System.out.println("No tienes suficiente dinero");
        }
    }

    public void consularSaldo(){
        System.out.printf("%d\n",this.saldo);
    }

}
