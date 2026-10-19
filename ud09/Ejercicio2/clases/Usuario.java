package clases;

public class Usuario {

    private String nombre;
    private int edad;
    private String correo;

    public Usuario(String nombre, int edad, String correo) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }

    public void mostrarInformacion() {
        System.out.printf("%s\n",this.nombre);
        System.out.printf("%d\n",this.edad);
        System.out.printf("%s\n\n",this.correo);
    }

    public void cambiarNombre(String nombre){
        this.nombre = nombre;
    }

    public void cambiarCorreo(String correo){
        this.correo = correo;
    }

    public void cumplirAnios() {
        ++edad;
    }
}