public class Main {

    private static final int FILAS = 10;
    private static final int COLUMNAS = 10;

    public static void main(String[] args) {
        int[][] vector = new int[FILAS][COLUMNAS];
        int[] diagonal = new int[FILAS];
        int contador = 0;

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                vector[i][j] = (int) (Math.random() * (300-200) + 200);
                System.out.printf("%5d", vector[i][j]);
            }
            System.out.println();
        }

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (i==j){
                    diagonal[contador] = vector[i][j];
                    contador++;
                }
            }
        }

        System.out.print("Diagonal desde la esquina superior izquierda a la esquina inferior derecha: ");
        for (int i = 0; i < FILAS; i++) {
            System.out.printf("%5d", diagonal[i]);
        }

        System.out.printf("\nMáximo %d\n", maximo(diagonal));
        System.out.printf("Mínimo %d\n", minimo(diagonal));
        System.out.printf("Media %f\n", media(diagonal));
    }

    private static int maximo(int[] vector){
        int max = 0;

        for (int i = 0; i < FILAS; i++) {
            if (vector[i] > max){
                max = vector[i];
            }
        }

        return max;
    }

    private static int minimo(int[] vector){
        int min = 300;

        for (int i = 0; i < FILAS; i++) {
            if (vector[i] < min){
                min = vector[i];
            }
        }

        return min;
    }

    private static float media(int[] vector){
        float media = 0;
        float cont = 0;

        for (int i = 0; i < FILAS; i++) {
            media = media + vector[i];
            cont++;
        }

        return (media/cont);
    }
}
