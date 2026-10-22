package clases ;

/**
 * Clase padre, o superclase.
 * Aquí se guarda lo común a cualquier animal. Perro y Gato heredan esta clase
 * con extends, así que reciben estos métodos. El nombre queda oculto:
 * las hijas lo consultan con getNombre(), no lo leen directamente.
 */
public class Animal {

    // private: ni Main ni las clases hijas pueden tocar el atributo.
    private String nombre ;

    /**
     * Constructor de la clase padre.
     * Las hijas lo llaman con super(nombre) para inicializar este atributo.
     * @param nombre
     */
    Animal(String nombre) {
        this.nombre = nombre ;
    }

    /**
     * Permite conocer el nombre sin abrir el atributo.
     * Así se respeta el ocultamiento también con las clases hijas.
     * @return el nombre del animal
     */
    public String getNombre() {
        return this.nombre ;
    }

    /**
     * Muestra el sonido genérico de un animal.
     * Las clases hijas pueden sobrescribir este método.
     */
    public void hablar() {
        System.out.println("El animal hace un sonido.") ;
    }

    /**
     * Define cómo interactúa un animal con otro.
     * Las clases hijas pueden sobrescribir este método.
     * @param animal
     */
    public void interactuar(Animal animal) {
        System.out.printf("%s observa a %s\n", this.nombre, animal.nombre) ;
    }
}