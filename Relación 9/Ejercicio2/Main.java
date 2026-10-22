import clases.Usuario;

public class Main {
    public static void main(String[] args) {

        clases.Usuario mario = new clases.Usuario("Mario", 17, "correo1@test.com");
        clases.Usuario pepe = new clases.Usuario("Pepe", 18, "correo2@test.com");

        mario.mostrarInformacion();
        pepe.mostrarInformacion();

        mario.cambiarNombre("Felipe");
        mario.cambiarCorreo("correo3@test.com");

        pepe.cumplirAnios();

        mario.mostrarInformacion();
        pepe.mostrarInformacion();

    }
}