package clases;

public class Revista extends Publicacion {

    private int numero;

    public Revista(String codigo, String titulo, int anio, int numero) {
        super(codigo, titulo, anio);
        this.numero = numero;
    }

    @Override
    public String toString() {
        return String.format(super.toString() + " - Número %d", this.numero);
    }

}
