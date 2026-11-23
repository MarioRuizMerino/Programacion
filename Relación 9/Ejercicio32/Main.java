public class Main {

    private static final int FILAS = 4;
    private static final int COLUMNAS = 5;

    public static void main(String[] args)  {

        int[][] vector = new int[FILAS][COLUMNAS];
        int temp1 = 0;

        System.out.println("Por favor, introduzca los números (enteros) en el array");

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                vector[i][j] = (int) (Math.random() * (999-100)+100);
            }
        }

        try {
            for (int i = 0; i < FILAS; i++) {

                int temp = 0;

                for (int j = 0; j < COLUMNAS; j++) {
                    System.out.printf("%5d     ", vector[i][j]);
                    temp = temp + vector[i][j];
                }
                System.out.printf("|");
                Thread.sleep(1000);
                System.out.printf("%5d\n", temp);
            }

            System.out.println("----------------------------------------------------------");

            for (int i = 0; i < COLUMNAS; i++) {

                int temp = 0;

                for (int j = 0; j < FILAS; j++) {
                    temp = temp + vector[j][i];
                }
                Thread.sleep(1000);
                System.out.printf("%5d     ", temp);
                temp1 += temp;

            }
            System.out.printf("|");
            Thread.sleep(1000);
            System.out.printf("%5d", temp1);
        } catch (InterruptedException ie){
            System.out.println("*ERROR");
        }
    }
}
