public class Main {
    
    private static final int FILAS = 3;
    private static final int COLUMNAS = 6;
    
    public static void main(String[] args) {
        int[][] vector = new int[FILAS][COLUMNAS];

        vector[0][0] = 0;
        vector[0][1] = 30;
        vector[0][2] = 2;
        vector[0][5] = 5;
        vector[1][0] = 75;
        vector[1][4] = 0;
        vector[2][2] = -2;
        vector[2][3] = 9;
        vector[2][5] = 11;

        System.out.println(imprimir(vector));
    }

    private static String imprimir(int[][] vector){
        String temp = "";

        for (int i = 0; i < FILAS; i++) {
            temp = temp + "\nFila " + i + " ";
            for (int j = 0; j < COLUMNAS; j++) {
                temp = temp + vector[i][j] + " ";
            }
        }

        return temp;
    }
}
