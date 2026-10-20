package clases;

public class Animal {

    protected String nombre;
    protected int edad;

    /**
     * @param nombre
     * @param edad
     * */

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void hablar(){
        System.out.println("---");
    }

    @Override
    public String toString() {
        return this.nombre + "-" + this.edad + " años\n";
    }

    public String getNombre()  {
        return this.nombre;
    }

    public int getEdad()  {
        return this.edad;
    }

}
