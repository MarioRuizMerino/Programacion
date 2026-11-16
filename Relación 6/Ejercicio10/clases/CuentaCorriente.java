package clases;

public class CuentaCorriente {

    private long numeroCuenta;
    private float saldo;

    private long aleatorio() {
        return (long) (Math.random() * (9999999999L - 1000000000L + 1) + 1000000000L);
    }

    public CuentaCorriente(float saldo) {
        this.numeroCuenta = aleatorio();
        this.saldo = saldo;
    }
    public CuentaCorriente() {
        this.numeroCuenta = aleatorio();
        this.saldo = 0f;
    }

    public void ingresar(float cantidad) {
        this.saldo += cantidad;
    }

    public void cargo(float cantidad) {
        this.saldo -= cantidad;
    }

    public void transferencia(CuentaCorriente cuenta, float cantidad) {
        this.saldo -= cantidad;
        cuenta.ingresar(cantidad);
    }


    public String toString() {
        return String.format("Número de cta: %d Saldo: %.2f €",this.numeroCuenta, this.saldo);
    }


}
