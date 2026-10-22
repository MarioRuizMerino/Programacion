package clases;

/**
 * Clase hija, o subclase.
 * extends Animal significa que un Perro es un Animal: hereda hablar()
 * e interactuar(), y aquí se adaptan a un perro. El nombre no se hereda
 * a la vista: se consulta con getNombre().
 */
public class Perro extends Animal {

    /**
     * Crea un perro utilizando el constructor de Animal.
     * super(nombre) tiene que ser la primera instrucción del constructor hijo.
     * @param nombre
     */
    public Perro(String nombre) {
        super(nombre) ;
    }

    /**
     * Sobrescritura: misma firma que Animal.hablar(), otro comportamiento.
     * @Override avisa al compilador de que se está reemplazando el método del padre.
     */
    @Override
    public void hablar() {
        System.out.printf("%s dice: Guau!! Guau!!\n", getNombre()) ;
    }

    /**
     * Define cómo interactúa un animal con otro.
     * El perro juega con cualquier animal.
     */
    @Override
    public void interactuar(Animal animal) {
        System.out.printf("%s mueve la cola y juega con %s\n", getNombre(), animal.getNombre()) ;
    }

}