public class Main{

    private static final int FILAS = 8;
    private static final int COLUMNAS = 8;
    private static final int POSICION[] = {8, 7, 6, 5, 4, 3, 2, 1};
    private static final char tablero[] = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};

    public static void main(String[] args) {
        int[][] ajedrez = new int[FILAS][COLUMNAS];
        String pos;
        int posh = 0;
        int posv;

        System.out.print("Introduzca la posición del alfil: ");
        pos = System.console().readLine();

        for (int i = 0; i < tablero.length; i++) {
            if (tablero[i] == pos.charAt(0)){posh  = i+1;}
        }

        posv = (int) (pos.charAt(1) - '0');

        System.out.println(posh);
        System.out.println(posv);


        int i = posh;
        int j = posv;
        int cont = 0;

        while(true){
            int temp = 0;
            temp = cont + temp;
            ajedrez[i+temp][j+temp] = 1;
            System.out.printf("%d %d\n", i+temp, j+temp);
            cont++;
        }



    }
}