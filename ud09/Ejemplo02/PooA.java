package Ejemplo02;

import Ejemplo02.clases.Gato;

public class PooA {
    public static void main(String[] args) {

        Gato garfield = new Gato("Garfield", 5, 7f);
        Gato gatoConBotas;

        // garfield.nombre = "Garfield";
        // garfield.edad = 5;
        garfield.color = "naranja";
        garfield.raza = "Exótico";
        // garfield.peso = 7f;

        garfield.maulla();

        System.out.printf("El gato se llama %s y tiene %d años \n", garfield.getNombre(), garfield.getEdad());

        gatoConBotas = new Gato() ;
        gatoConBotas.nombre = "clases.Gato con Botas" ;
        gatoConBotas.edad = 7;
        gatoConBotas.color = "naranja";
        gatoConBotas.raza = "atigrado";
        gatoConBotas.peso = 5f;
        gatoConBotas.sexo = "macho";

        System.out.printf("El gato se llama %s y tiene %d años \n", gatoConBotas.getNombre(), gatoConBotas.getEdad());

        gatoConBotas.come();
    }
}
