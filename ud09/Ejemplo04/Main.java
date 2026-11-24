import java.util.Scanner;

/**
 * The type Main.
 */
public class Main {

    private static final int N = 4;
    private static final int INTENTOS = 10;

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {

        int fila;
        int columna;

        int intentos = 0;
        int[][] panel = new int[N][N];
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CANDADO MATRICIAL ===");
        System.out.printf("Tu objetivo consiste en dejar todas las celdas a 0 antes de agotar %d intentos\n", INTENTOS);

        // inicializar panel
        inicializar(panel);
        establecerEstadoInicial(panel);

        do {
            System.out.println("BORRAR");

            mostrarPanel(panel);

            // mostrar los intentos reazliados
            System.out.printf("Intentos. %d/%d", intentos, INTENTOS);

            System.out.print("\nFila: ");
            fila = sc.nextInt();

            System.out.print("Columa: ");
            columna = sc.nextInt();

            System.out.printf("-> Pulsando nodo [%d, %d]\n", fila, columna);
            pulsarCelda(fila, columna, panel);
            intentos++;

        } while (intentos < INTENTOS && !estaDesbloqueado(panel));

        sc.close();

    }

    /**
     * Inicializar el panel a 0.
     *
     * @param panel the panel
     */
    public static void inicializar(int[][] panel){
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                panel[i][i] = 0;
            }
        }
    }

    /**
     * Establecer estado inicial.
     * Generamos de forma aleatoria posiciones de fila y columna dentro del
     * panel y "pulsamos la celda". Repetimos N veces el proceso
     *
     * @param panel the panel
     */
    public static void establecerEstadoInicial(int[][] panel){

        int fila;
        int columna;

        for (int i = 0; i < N; i++) {
            fila = (int) (Math.random() * N);
            columna = (int) (Math.random() * N);

                pulsarCelda(fila, columna, panel);
        }

    }

    public static void mostrarPanel(int[][] panel){

        // dibujamos los índices
        System.out.printf("    ");
        for (int i = 0; i < N; i++) {
            System.out.printf("%d ", i);
        }

        // dibujamos la línea
        System.out.print("\n  +");
        for (int i = 0; i < N; i++) {
            System.out.print("--");
        }
        // mostramos el contenido del panel
        for (int i = 0; i < N; i++) {
            System.out.printf("\n%d |", i);
            for (int j = 0; j < N; j++) {
                System.out.printf("%2d", panel[i][j]);
            }
        }
        System.out.println();
    }

    /**
     * Pulsar celda.
     *
     * @param fila    the fila
     * @param columna the columna
     * @param panel   the panel
     */
    public static void pulsarCelda(int fila, int columna, int[][] panel){

        // modificamos la fila
        for (int i = 0; i < N; i++) {
            panel[fila][i] = (panel[fila][i]==2)?0:panel[fila][i]+1;
        }
        for (int i = 0; i < N; i++) {
            if (i != fila){
                // Otra manera de hacerlo:
                panel[i][columna] = (panel[i][columna]+1)%3;
            }
        }

    }
    public static boolean estaDesbloqueado(int[][] panel){

        boolean desbloqueado = true;

        while(desbloqueado){
            for (int i = 0; i < N; i++) {
                for (int j = 0; i < N; i++) {
                    if (panel[i][j]  != 0){
                        desbloqueado = false;
                    }
                }
            }
        }

        return desbloqueado;
    }

}
