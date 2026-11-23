public class Main {

    private static final int FILAS = 6;
    private static final int COLUMNAS = 10;

    public static void main(String[] args) {
        int[][] vector = new int[FILAS][COLUMNAS];

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                vector[i][j] = (int) (Math.random() * 1001);
            }
        }
        imprimir(vector);
    }

    private static void imprimir(int[][] vector){
        int[] maximo1;
        int[] minimo1;
        esIgual(vector);

        System.out.printf("%9d%6d%6d%6d%6d%6d%6d%6d%6d%6d\n",0,1,2,3,4,5,6,7,8,9);
        System.out.print("__________________________________________________________________\n");
        for (int i = 0; i < FILAS; i++) {
            System.out.printf("%d |",i);
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf("%6d",vector[i][j]);
            }
            System.out.printf(" |\n");
        }
        System.out.print("__________________________________________________________________");

        maximo1 = maximo(vector);
        minimo1 = minimo(vector);
        System.out.printf("\nEl máximo es %d y está en la fila %d, columna %d", vector[maximo1[0]][maximo1[1]], maximo1[0], maximo1[1]);
        System.out.printf("\nEl mínimo es %d y está en la fila %d, columna %d", vector[minimo1[0]][minimo1[1]], minimo1[0], minimo1[1]);
    }

    private static int[] maximo(int[][] vector){
        int[] maximo = new int[2];


        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if(vector[maximo[0]][maximo[1]] < vector[i][j]){
                    maximo[0] = i;
                    maximo[1] = j;
                }
            }
        }

        return maximo;
    }

    private static int[] minimo(int[][] vector){
        int[] minimo = new int[2];


        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {

                if(vector[minimo[0]][minimo[1]] > vector[i][j]){
                    minimo[0] = i;
                    minimo[1] = j;
                }
            }
        }

        return minimo;
    }

    private static void esIgual(int[][] vector){

        int posicion = 0;
        int columna = 0;
        int fila = 0;

        while(posicion < FILAS*COLUMNAS){

            if (columna==10){
                columna=0;
                fila++;
            }

            for (int i = 0; i <= fila; i++) {

                for (int j = 0; j <= columna; j++) {
                    if (vector[fila][columna] == vector[i][j] && (fila!=i || columna!=j)) {
                        vector[i][j] = (int) (Math.random() * 1001);
                    }
                }
            }


            columna++;
            posicion++;
        }
    }
}
