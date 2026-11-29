import clases.Bosque;
import clases.Parcela;
import java.util.InputMismatchException;

public class Main {

    private static int ciclo = 1;

    public static void main(String[] args) {

        jugar();
    }

    public static void jugar() {

        int dimension;
        Bosque bosque;

        try {

            System.out.println("=== SIMULADOR DE INCENDIO FORESTAL ===");
            System.out.print("Introduce el tamaño del bosque cuadrado (4-20): ");
            dimension = Integer.parseInt(System.console().readLine());

            bosque = new Bosque(dimension, dimension);

            pantallaInicio(bosque);

            while(bosque.contarFocosActivos() > 0) {
                ciclos(bosque);
            }

            bosque.mostrarInformeFinal(ciclo);

        } catch (NumberFormatException e) {
            System.out.println("Error: Debes introducir un número entero válido.");
        }

    }

    public static void pantallaInicio(Bosque bosque) {

        int fila;
        int columna;

        System.out.println("\n=== INICIO DE LA SIMULACIÓN ===");
        System.out.println("Leyenda: [T] Árbol (3t) | [m] Matorral (1t) | [a] Agua | [~] Cortafuegos | [^] Roca " +
                           "| [*] Fuego | [#] Ceniza\n");

        bosque.mostrarMapa();

        do {

            System.out.print("Introduce fila de impacto del rayo (0-3): ");
            fila = Integer.parseInt(System.console().readLine());
            System.out.print("Introduce columna de impacto del rayo (0-3): ");
            columna = Integer.parseInt(System.console().readLine());

        } while(!bosque.iniciarIncendio(fila, columna));
        System.out.println();
    }

    public static void ciclos(Bosque bosque) {

        System.out.printf("=== CICLO %d (Focos activos: %d) ===\n", ciclo, bosque.contarFocosActivos());
        bosque.mostrarMapa();

        bosque.avanzarCiclo();
        ciclo++;

        System.out.println("\nPulsa ENTER para avanzar ciclo...");
        System.console().readLine();
    }

}
