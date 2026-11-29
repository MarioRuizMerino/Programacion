import java.util.InputMismatchException;

public class Main {

    private static final int FILAS = 4;
    private static final int COLUMNAS = 4;

    static void main(String[] args) {

        int[][] panel = new int[FILAS][COLUMNAS];
        int cont = 0;

        iniciar(panel);

        do {

            mostrarPanel(panel);
            jugar(panel, cont);
            cont++;

        } while (cont < 10 && comprobador(panel));

        if (!comprobador(panel)) {
            System.out.println("¡ACCESO CONCEDIDO!");
        }else if (cont == 10) {
            System.out.println("¡ALARMA ACTIVADA!");
        }
    }

    public static void iniciar(int[][] panel){
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                panel[i][j] = (int) (Math.random() * 3);
            }
        }
    }

    public static void mostrarPanel(int[][] panel){

        System.out.print("   ");
        for (int i = 0; i < COLUMNAS; i++) {
            System.out.printf(" %d", i);
        }

        System.out.println();
        System.out.print("  +");

        for (int i = 0; i < COLUMNAS; i++) {
            System.out.print("--");
        }

        System.out.println();
        for (int i = 0; i < FILAS; i++) {
            System.out.printf("%d |", i);
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf(" %d", panel[i][j]);
            }
        System.out.println();
        }
    }

    public static void jugar(int[][] panel, int cont){

        int x;
        int y;
        try {
            System.out.printf("Intentos restantes: %d\n", 10-cont);
            System.out.printf("Introduce fila (0-%d): ", FILAS-1);
            x = Integer.parseInt(System.console().readLine());
            System.out.printf("Introduce columna (0-%d): ", COLUMNAS-1);
            y = Integer.parseInt(System.console().readLine());

            for (int i = 0; i < FILAS; i++) {
                panel[i][y] = (panel[i][y]+1)%3;
            }
            for (int i = 0; i < COLUMNAS; i++) {
                if (i != y) {
                    panel[x][i] = (panel[x][i]+1)%3;
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("**ERROR: Introduce un número entero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("**ERROR: Introduce un número dentro del panel.");
        }
    }

    public static boolean comprobador(int[][] panel){
        boolean valor = false;
        int cont = 0;

        while(!valor && cont<FILAS*COLUMNAS+2) {
            for (int i = 0; i < FILAS; i++) {
                for (int j = 0; j < COLUMNAS; j++) {
                    if (panel[i][j] != 0) {
                        valor = true;
                    }
                    cont++;
                }
            }
        }

        return valor;
    }

}
