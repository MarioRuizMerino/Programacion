import clases.JugadorArcade;
import clases.Guerrero;
import clases.Ninja;
import clases.Juego;

import java.util.Scanner;

/**
 * The type Main.
 */
public class Main {
    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {

        Juego juego;
        int opcion;
        String nombre;

        Scanner entrada = new Scanner(System.in);

        do {
        System.out.println("==== OCARINA OF TIME REMASTERED ====");

        System.out.println("1. Guerrero");
        System.out.println("2. Ninja");
        System.out.println("0. Salir");

        System.out.print("Selecciona personaje con el que quieres jugar: ");
        opcion = entrada.nextInt();

        switch (opcion) {
            case 0: break;
            case 1:
                nombre = leerNombre(entrada);
                juego = new Juego(new Guerrero(nombre));
                juego.jugar();
                break;
            case 2:
                nombre = leerNombre(entrada);
                juego = new Juego(new Ninja(nombre));
                juego.jugar();
                break;
            default:
                System.out.println("**ERROR: el tipo de personaje no existe");
                break;
        }

        }while(opcion!=0);

        entrada.close();

    }

    private static String leerNombre(Scanner entrada) {
        String nombre;

        System.out.println("Nombre del personaje");
        nombre = entrada.next();

        return nombre;
    }
}
