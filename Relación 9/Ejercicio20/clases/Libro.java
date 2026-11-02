package clases;

public class Libro extends Publicacion {

    private String autor;
    private boolean prestado;

    public Libro(String codigo, String titulo, int anio, String autor) {
        super(codigo, titulo, anio);
        this.autor = autor;
        this.prestado = false;
    }

    public void mostrarInformacion() {
        System.out.printf("%s", this.getTitulo());
        System.out.printf("%s", this.autor);
        System.out.printf(this.prestado == false ? "%s - %s - Disponible" : "%s - %s - No disponible", this.getTitulo(), this.autor);
    }

    public void prestar() {
        if (!prestado) {
            prestado = true;
        } else {
            System.out.printf("El libro %s ya está prestado\n", this.getTitulo());
        }
    }

    public void devolver() {
        if (prestado) {
            prestado = false;
        } else {
            System.out.printf("No se devolver %s: ya está disponible\n", this.getTitulo());
        }
    }

    public boolean getPrestado() {
        return !prestado;
    }

    public String estarDisponible() {
        return String.format("%s - %s - %s", this.getTitulo(), this.autor, !prestado ? "Disponible" : "Prestado");
    }

    @Override
    public String toString() {
        return String.format(super.toString() + " - %s", this.estarDisponible());
    }
}
