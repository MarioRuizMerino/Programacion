package clases;

/**
 * Otra clase hija de Animal.
 * Hereda lo mismo que Perro, pero sobrescribe los métodos a su manera
 * y añade ronronea(), que solo existe en Gato.
 */
public class Gato extends Animal {

    /**
     * Crea un gato utilizando el constructor de Animal.
     * @param nombre
     */
    public Gato(String nombre) {
        super(nombre) ;
    }

    /**
     * Método propio de Gato. No está en Animal, así que una variable
     * de tipo Animal no puede llamarlo aunque el objeto sea un gato.
     */
    public void ronronea() {
        System.out.printf("%s hace: Brrrrrrrr!!\n", getNombre()) ;
    }

    /**
     * Sobrescribe el método para mostrar el maullido.
     */
    @Override
    public void hablar() {
        System.out.printf("%s dice: Miaaaauuuuu!!\n", getNombre()) ;
    }

    /**
     * Interactúa de forma diferente según el tipo de animal.
     * El gato bufa si se encuentra con un perro y, si es un gato, actúa por defecto.
     */
    @Override
    public void interactuar(Animal animal) {

        // instanceof pregunta si el objeto es, en concreto, un Perro.
        if (animal instanceof Perro) {
            System.out.printf("%s se le eriza el pelo y bufa a %s\n", getNombre(), animal.getNombre()) ;
        } else {

            // super.interactuar(...) usa la versión del padre, no esta.
            super.interactuar(animal) ;
        }
    }

}