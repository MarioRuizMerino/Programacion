public class Main {

    private static final int FILAS = 6;
    private static final int COLUMNAS = 6;

    public static void main(String[] args) {

        int[][] imagen = new int[FILAS][COLUMNAS];

        menu(imagen);
    }

    public static void menu(int[][] imagen){

        int opcion = 0;
        iniciar(imagen);

        try {
            do {

                System.out.println("=== PROCESADOR DE IMAGEN (6x6) ===");
                System.out.println("1. Negativo");
                System.out.println("2. Binarizar (umbral)");
                System.out.println("3. Espejo horizontal");
                System.out.println("4. Rotar 90° derecha");
                System.out.println("5. Filtro de suavizado (3x3)");
                System.out.println("6. Histograma de tonos");
                System.out.println("0. Salir");
                System.out.print("Elige opción: ");
                opcion = Integer.parseInt(System.console().readLine());

                switch (opcion) {
                    case 1:

                        negativo(imagen);
                        break;

                    case 2:

                        binarizar(imagen);
                        break;

                    case 3:

                        espejo(imagen);
                        break;

                    case 4:

                        rotar(imagen);
                        break;

                    case 5:

                        suavizado(imagen);
                        break;

                    case 6:
                        brillo(imagen);
                        break;

                    default:
                        break;
                }

            } while (opcion!=0);
        }catch (NumberFormatException e){
            System.out.println("**ERROR: Introduce un número entero.");
        }
    }

    public static void iniciar(int[][] imagen){
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                imagen[i][j] = (int) (Math.random()*256);
                System.out.printf("%5d", imagen[i][j]);
            }
            System.out.println();
        }
    }

    public static void negativo(int[][] imagen){

        System.out.println("\n\n=== RESULTADO: NEGATIVO ===  ");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf("%5d", 255-imagen[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void binarizar(int[][] imagen){

        int num;

        System.out.print("Introduce un número entre 0 y 255: ");
        num = Integer.parseInt(System.console().readLine());

        System.out.println("\n\n=== RESULTADO: BINARIZACIÓN ===  ");

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (imagen[i][j] >= num) {
                    System.out.printf("%5d", 255);
                } else{
                    System.out.printf("%5d", 0);
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void espejo(int[][] imagen){

        System.out.println("\n\n=== RESULTADO: ESPEJO HORIZONTAL ===");
        for (int i = 0; i < FILAS; i++) {
            for (int j = COLUMNAS-1; 0 < j ; j--) {
                System.out.printf("%5d", imagen[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void rotar(int[][] imagen){

        System.out.println("\n\n=== RESULTADO: ROTAR 90º ===");
        for (int i = 0; i < COLUMNAS ; i++) {
            for (int j = FILAS-1; -1 < j; j--) {
                System.out.printf("%5d", imagen[j][i]);
            }
            System.out.println();
        }
        System.out.println();

    }

    public static void suavizado(int[][] imagen){

        int total = 0;

        for (int i = 1; i < FILAS-1; i++) {
            for (int j = 1; j < COLUMNAS-1; j++) {

                for (int k = i-1; k <= i+1; k++) {
                    for (int l = j-1; l <= j+1 ; l++) {
                      total += imagen[k][l];
                    }
                }
                imagen[i][j] = (int) (total/9);
                total = 0;
            }
        }

        imprimir(imagen);
    }

    public static void brillo(int[][] imagen){

        int oscuro = 0;
        int gris = 0;
        int claro = 0;

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (imagen[i][j] <= 84) {
                    oscuro++;
                } else if (imagen[i][j] <= 170) {
                    gris++;
                } else {
                    claro++;
                }
            }
        }

        System.out.printf("\n\nHay %d pixeles oscuros, %d grises y %d claros.\n\n", oscuro, gris, claro);
    }

    public static void imprimir(int[][] imagen){
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf("%5d", imagen[i][j]);
            }
            System.out.println();
        }
    }
}
