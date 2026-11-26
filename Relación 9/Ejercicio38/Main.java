public class Main{

    private static final int FILAS = 8;
    private static final int COLUMNAS = 8;
    private static final int[] POSICION = {8, 7, 6, 5, 4, 3, 2, 1};
    private static final char[] tablero = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};

    public static void main(String[] args) {
        int[][] ajedrez = new int[FILAS][COLUMNAS];
        String pos;
        int posh = 0;
        int posv;

        System.out.print("Introduzca la posición del alfil: ");
        pos = System.console().readLine();

        for (int i = 0; i < tablero.length; i++) {
            if (tablero[i] == pos.charAt(0)){posh  = i;}
        }

        posv = (int) (pos.charAt(1) - '0');

        System.out.println(posh);
        System.out.println(posv);


        int j = posh;
        int i = 8-posv;
        int cont = 0;
        int cont1 = 0;

        ajedrez[i][j] = 2;

        imprimirTablero(ajedrez);
        while(true){
            if (cont+i >=8 || cont+j >=8){
                break;
            }
            int temp = 0;
            temp = cont + temp;
            ajedrez[i+temp][j+temp] = 1;
            System.out.printf("%d %d\n", i+temp, j+temp);
            cont++;
        }
        cont = 0;
        imprimirTablero(ajedrez);
        while(true){
            if (cont+i >=8 || cont+j >=8 || cont+i <=0 || cont+j <=0){
                break;
            }
            int temp = -1;
            temp = cont + temp;
            ajedrez[i+temp][j+temp] = 1;
            System.out.printf("%d %d\n", i+temp, j+temp);
            cont--;
        }
        cont = 0;
        imprimirTablero(ajedrez);
        while(true){
            if (cont+i >=8 || cont+j >=8 || i+cont < 0 || cont+j <0){
                break;
            }
            int temp = 0;
            int temp1 = 0;
            temp = cont + temp;
            temp1 = cont1 + temp1;
            ajedrez[i+temp][j+temp1] = 1;
            System.out.printf("%d %d\n", i+temp, j+temp1);
            cont--;
            cont1++;
        }
        cont = 0;
        cont1 = 0;

        imprimirTablero(ajedrez);
        while(true){
            if (cont+i >=8 || cont+j >=8 || cont+i < 0 || j+cont1 <0){
                break;
            }
            int temp = 0;
            int temp1 = 0;
            temp = cont + temp;
            temp1 = cont1 + temp1;
            ajedrez[i+temp][j+temp1] = 1;
            System.out.printf("%d %d\n", i+temp, j+temp1);
            cont++;
            cont1--;
        }
        imprimirTablero(ajedrez);



    }

    private static void imprimirTablero(int[][] ajedrez){
        for (int k = 0; k < FILAS; k++) {
            for (int l = 0; l < COLUMNAS; l++) {
                System.out.printf("%d  ", ajedrez[k][l]);
            }
            System.out.println();
        }
    }
}
