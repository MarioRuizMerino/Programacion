package clases;

public class Programador extends Empleado {

    private final float HORAEXTRA = 20f;

    private float horasExtra;

    public Programador(String nombre, float salarioBase, float horasExtra) {
        super(nombre, salarioBase);
        this.horasExtra = horasExtra;
    }

    @Override
    public float calcularSalario(){
        return super.calcularSalario() + (this.horasExtra * HORAEXTRA);
    }

}
