package clases;

/**
 * The type Libro.
 */
public class Libro {

    private String titulo;
    private String autor;
    private boolean prestado;

    /**
     * Instantiates a new Libro.
     *
     * @param titulo the titulo
     * @param autor  the autor
     */
    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.prestado = false;
    }

    /**
     * Mostrar informacion.
     */
    public void mostrarInformacion() {
        System.out.printf("%s", this.titulo);
        System.out.printf("%s", this.autor);
        System.out.printf(prestado==false? "%s - %s - Disponible":"%s - %s - No disponible", this.titulo, this.autor );
    }

    /**
     * Prestar.
     */
    public void prestar() {
        if (prestado==false) {
            prestado = true;
        }  else if (prestado==true) {
            System.out.printf("No se puede prestar %s: ya está prestado", this.titulo);
        }
    }

    /**
     * Devolver.
     */
    public void devolver() {
        if (prestado==true) {
            prestado = false;
        }   else if (prestado==false) {
            System.out.printf("No se devolver %s: ya está disponible", this.titulo);
        }
    }

    /**
     * Estar disponible.
     */
    public void estarDisponible() {
        System.out.printf(prestado==false? "%s - %s - Disponible":"%s - %s - No disponible", this.titulo, this.autor );
}
