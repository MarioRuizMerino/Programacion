package clases;

public class Empleado {

    private String nombre;
    private float salarioBase;

    public Empleado(String nombre, float salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public String getNombre() {
        return this.nombre;
    }

    public float calcularSalario(){
        return this.salarioBase;
    }
}
