package clases;

public class Publicacion {

    private String codigo;
    private String titulo;
    private int anio;

    public Publicacion(String codigo, String titulo, int anio) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getAnio() {
        return anio;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %d", this.codigo, this.titulo, this.anio);
    }

    @Override
    public boolean equals(Object obj) {
        return this.codigo.equals(((Publicacion) obj).codigo);
    }

    @Override
    public int hashCode() {
        return this.codigo.hashCode();
    }
}
