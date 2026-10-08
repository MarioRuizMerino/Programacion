import java.util.Scanner;
import java.util.Locale;

public class EntradaAvanzada {

    public static void main(String[] args) {

        Scanner entrada ;
        String nombre ;
        String apellido ;
        int edad ;
        float estatura;
        String linea;
        String direccion;

        entrada = new Scanner(System.in) ; // Otro método de entrada de información

        entrada.useLocale(Locale.ENGLISH); // Para usar el punto como serapador decimal

        // entrada = new Scanner(System.in).useLocale(Locale.ENGLISH) ;
        // Abreviatura

        // Nombre
        System.out.print("Dime tu nombre: ");
        nombre = entrada.nextLine();

        System.out.print("Y ahora tu apellido: ");
        apellido = entrada.nextLine();

        System.out.printf("Hola, %s %s, ¡encantado de concerte!\n", nombre, apellido);

        // Edad
        System.out.print("¿Cuál es tu edad? ");
        edad = entrada.nextInt();

        System.out.printf("Tienes %d años\n", edad);

        // Estatura
        System.out.print("¿Cuál es tu estatura?: ");
        estatura = entrada.nextFloat();

        linea = String.format(Locale.ENGLISH, "Mides %.2f metros", estatura ); // Para que en la consola también se use el punto
        System.out.println(linea);


        entrada.nextLine(); // Vacíamos el buffer de teclado


        // Dirección
        System.out.print("Dame tu direccion: ");
        direccion = entrada.nextLine();

        System.out.printf("Vives en: %s\n", direccion);

        entrada.close(); // Debemos cerrar el flujo de entrada de datos
    }
}