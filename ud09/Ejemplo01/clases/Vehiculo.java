package Ejemplo01.clases;

public class Vehiculo {

    private String marca;

    Vehiculo() {
        this.marca = "Genérica";
    }

    /**
     * @param marca
     * */

    Vehiculo(String marca) {
        this.marca = marca;
    }


    @Override
    public String toString() {
        return this.marca;
    }
}
