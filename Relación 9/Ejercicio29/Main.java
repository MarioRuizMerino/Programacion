public class Main {

    private static final int FILAS = 4;
    private static final int COLUMNAS = 5;

    public static void main(String[] args) {

        int[][] tabla = new int[FILAS][COLUMNAS];
        int posicion;
        int fila = 0;
        int columna = 0;

        iniciar(tabla);
        mostrar(tabla);

        try {
            System.out.print("Introduzca una posición (1-20): ");
            posicion = Integer.parseInt(System.console().readLine())-1;

            if (posicion==4){
                columna=4;
                posicion=0;
            }

            for (int i = 5; i <= posicion; ) {
                posicion-=5;
                columna= posicion;
                fila++;
            }
            System.out.printf("Fila: %d\n", fila);
            System.out.printf("Columna: %d\n", columna);
            System.out.printf("valor: %d\n", tabla[fila][columna]);

        } catch (NumberFormatException e) {
            System.out.println("**ERROR: Introduzca un número entero");
        }
    }

    private static void iniciar(int[][] tabla){
        for (int fil = 0; fil < FILAS; fil++) {

            for (int col = 0; col < COLUMNAS; col++) {
                tabla[fil][col] = (int) ((Math.random() * 99) + 1);
            }

        }
    }

    private static void mostrar(int[][] tabla){
        for (int fil = 0; fil < FILAS; fil++) {

            for (int col = 0; col < COLUMNAS; col++) {
                System.out.printf("%3d ", tabla[fil][col]);
            }
            System.out.println();
        }
    }
}
