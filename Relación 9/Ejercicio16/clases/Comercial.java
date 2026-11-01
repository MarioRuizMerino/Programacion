package clases;

public class Comercial extends Empleado {

    private final float COMISION = 0.05f;

    private float ventas;

    public Comercial(String nombre, float salarioBase, float ventas) {
        super(nombre, salarioBase);
        this.ventas = ventas;
    }

    @Override
    public float calcularSalario(){
        return super.calcularSalario() + (this.ventas * COMISION);
    }

}
