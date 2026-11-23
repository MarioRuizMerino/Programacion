public class Main {

    private static final int PAIS = 4;
    private static final int COLUMNA = 10;

    public static void main(String[] args) {

        String[] pais = {"España", "Rusia", "Japón", "Australia"};
        int[][] vector = new int[PAIS][COLUMNA];

        System.out.printf("%65s", "MED MIN MAX");

        for (int i = 0; i < pais.length; i++) {
            int med = 0;
            int min = 210;
            int max = 140;
            System.out.println();
            System.out.printf("%10s:", pais[i]);

            for (int j = 0; j < COLUMNA; j++) {
                vector[i][j] = (int) (Math.random() * (210 - 140) +140 );
                med = med + vector[i][j];
                if (vector[i][j]  < min) min = vector[i][j];
                if (vector[i][j]  > max) max = vector[i][j];
                System.out.printf("%4d",vector[i][j]);
            }
            System.out.printf(" | %d %d %d",med/COLUMNA, min, max);
        }

    }
}
