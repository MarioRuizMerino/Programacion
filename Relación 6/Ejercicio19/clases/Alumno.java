package clases;

public class Alumno {

    private String nombre;
    private String dni;
    private String curso;

    public Alumno(String nombre, String dni, String curso) {
        this.nombre = nombre;
        this.dni = dni;
        this.curso = curso;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDNI() {
        return dni;
    }

    public String getCurso() {
        return curso;
    }


    @Override
    public String toString() {
        return String.format("%s - %s - %s", this.dni, this.nombre, this.curso);
    }

    @Override
    public boolean equals(Object obj) {
        return this.dni.equals( ((Alumno) (obj)).dni);
    }

    @Override
    public int hashCode() {
        return this.dni.hashCode();
    }
}
