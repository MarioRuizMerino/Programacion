import clases.Animal;
import clases.Gato;
import clases.Perro;

/**
 * Ejemplo de herencia y polimorfismo con Animal, Perro y Gato.
 */
public class Main {

    public static void main(String[] args) {

        // La variable y el objeto son de la misma clase.
        Perro scooby = new Perro("Scooby-Doo");
        Gato tom     = new Gato("Tom");

        // Polimorfismo: la variable es del padre, pero el objeto es de una hija.
        // Sirve porque un Perro es un Animal y un Gato también.
        Animal pluto    = new Perro("Pluto");
        Animal silvestre = new Gato("Silvestre");

        // Se ejecuta la versión de hablar() de la clase real del objeto,
        // no la de la variable. Por eso pluto ladra y silvestre maúlla.
        scooby.hablar();
        tom.hablar();
        pluto.hablar();
        silvestre.hablar();

        System.out.println();

        // Interacciones según el tipo de animal.
        scooby.interactuar(pluto);
        scooby.interactuar(tom);
        tom.interactuar(scooby);
        silvestre.interactuar(pluto);
    }

}