public class Main {

    private static final int FILAS = 4;
    private static final int COLUMNAS = 4;

    public static void main(String[] args) {

        int[][] almacen = new int[FILAS][COLUMNAS];

        menu(almacen);

    }

    public static void menu(int[][] almacen){

        int opcion;

        rellenar(almacen);

        try {
            do {

                System.out.println("\n\n=== GESTIÓN DE INVENTARIO ===");
                System.out.println("1. Mostrar inventario completo");
                System.out.println("2. Consultar stock de un almacén");
                System.out.println("3. Consultar stock de un producto");
                System.out.println("4. Alertas de stock bajo (< 5 uds)");
                System.out.println("5. Estadísticas generales");
                System.out.println("6. Traspaso entre almacenes");
                System.out.println("0. Salir");

                System.out.print("Elige opción: ");
                opcion = Integer.parseInt(System.console().readLine());
                System.out.println();

                switch (opcion) {
                    case 1:

                        mostrarPantalla(almacen);
                        break;

                    case 2:

                        System.out.print("Introduce el número del almacén (0-3): ");
                        opcion = Integer.parseInt(System.console().readLine());
                        stockAlmacen(almacen, opcion);
                        break;

                    case 3:

                        System.out.print("Introduce el número del producto (0-4): ");
                        opcion = Integer.parseInt(System.console().readLine());
                        stockProducto(almacen, opcion);
                        break;

                    case 4:

                        stockBajo(almacen);
                        break;

                    case 5:
                        estadisticas(almacen);
                        break;

                    case 6:
                        traspasar(almacen);
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema de gestión...");
                        break;

                    default:
                        System.out.println("**WARNING: Introduce un número correcto.");
                        break;


                }

            } while (opcion != 0);
        } catch (NumberFormatException e) {
            System.out.println("**ERROR: Introduce un número entero.");
        }
    }

    public static void mostrarPantalla(int[][] almacen){

        System.out.print("        ");
        for (int i = 0; i < COLUMNAS; i++) {
            System.out.printf("P%d   ",i);
        }

        System.out.print("\n      +--");
        for (int i = 0; i < COLUMNAS; i++) {
            System.out.print("----");
        }

        for (int i = 0; i < FILAS; i++) {
            System.out.printf("\nAlm %d |", i);
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf(" %2d  ", almacen[i][j]);
            }
        }
    }

    public static void rellenar(int[][] almacen){
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                almacen[i][j] = (int) (Math.random() * 51);
            }
        }
    }

    public static void stockAlmacen(int[][] almacen, int seleccion){

        int total = 0;

        System.out.printf("-> Almacen %d:", seleccion);

        for (int i = 0; i < COLUMNAS-1; i++) {
            System.out.printf(" P%d (%d) |", i, almacen[seleccion][i]);
            total += almacen[seleccion][i];
        }

        System.out.printf(" P%d (%d)", COLUMNAS-1, almacen[seleccion][COLUMNAS-1]);
        total += almacen[seleccion][COLUMNAS-1];


        System.out.printf("\n-> Total almacenado : %d", total);
    }

    public static void stockProducto(int[][] almacen, int seleccion){

        int total = 0;

        System.out.printf("-> Producto %d:", seleccion);

        for (int i = 0; i < COLUMNAS-1; i++) {
            System.out.printf(" Alm%d (%d) |", i, almacen[i][seleccion]);
            total += almacen[i][seleccion];
        }

        System.out.printf(" Alm%d (%d)", FILAS-1, almacen[FILAS-1][seleccion]);
        total += almacen[FILAS-1][seleccion];


        System.out.printf("\n-> Total almacenado : %d", total);
    }

    public static void stockBajo(int[][] almacen){

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {

                if (almacen[i][j] < 5){
                    System.out.printf("[ALERTA] Alm%d - Producto %d: %d uds.", i, j, almacen[i][j]);
                    if (almacen[i][j] == 0){
                        System.out.print(" (AGOTADO)");
                    }
                    System.out.println();
                }
            }
        }

    }

    public static void estadisticas(int[][] almacen){
        System.out.println("\n=== ESTADÍSTICAS DE RED ===");

        System.out.printf("- Almacén más saturado: Almacén %s\n", saturado(almacen));
        System.out.printf("- Producto más abundante: Producto %s\n", abundante(almacen));
        System.out.printf("- Media de stock por celda: %.2f unidades\n", media(almacen));
        System.out.printf("- Ocupación global de almacenes: %s\n",ocupacion(almacen));

    }

    public static String saturado(int[][] almacen){

        int alm = 0;
        int stock = 0;
        int temp = 0;

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                stock += almacen[i][j];
            }
            if (stock > temp){
                temp = stock;
                alm = i;
            }
            stock = 0;
        }

        return String.format("%d (%d)", alm, temp);
    }

    public static String abundante(int[][] almacen){

        int producto = 0;
        int stock = 0;
        int temp = 0;

        for (int i = 0; i < COLUMNAS; i++) {
            for (int j = 0; j < FILAS; j++) {
                stock += almacen[j][i];
            }
            if (stock > temp){
                temp = stock;
                producto = i;
            }
            stock = 0;
        }

        return String.format("%d (%d)", producto, temp);
    }

    public static float media(int[][] almacen){

        float suma = 0;
        float division = FILAS*COLUMNAS;

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                suma += almacen[i][j];
            }
        }

        return suma/division;
    }

    public static String ocupacion(int[][] almacen){

        float media = media(almacen);

        return String.format("%.2f%%", (media*100)/(50));

    }

    public static void traspasar(int[][] almacen){

        int producto;
        int origen;
        int destino;
        int cant;

        System.out.print("Producto (0-4): ");
        producto = Integer.parseInt(System.console().readLine());
        System.out.print("Almacén origen (0-3): ");
        origen = Integer.parseInt(System.console().readLine());
        System.out.print("Almacén destino (0-3): ");
        destino = Integer.parseInt(System.console().readLine());

        System.out.printf("Cantidad a mover (0-%d): ", almacen[origen][producto]);
        cant = Integer.parseInt(System.console().readLine());

        if (almacen[origen][producto] > cant){
            almacen[origen][producto] -= cant;
            almacen[destino][producto] += cant;
            System.out.println("-> Traspaso realizado con éxito.");
        } else {
            System.out.println("**ERROR: Stock insuficiente");
        }
    }
}
