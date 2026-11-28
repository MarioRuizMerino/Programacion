public class Main {
    
    private static final int FILAS = 4; 
    private static final int COLUMNAS = 5; 
    
    public static void main(String[] args) {

        int x;
        int y;

        int[][] mapa = new int[FILAS][COLUMNAS];

        System.out.println("¡BUSCA EL TESORO!");

        mapa[generador()[0]][generador()[1]] = 2;

        mapa[generador()[0]][generador()[1]] = 4;


        try {
            while(true) {
                System.out.println();
                mostrarMapa(mapa, false);
                System.out.println();
                System.out.print("Coordenada x: ");
                x = Integer.parseInt(System.console().readLine());
                System.out.print("Coordenada y: ");
                y = Integer.parseInt(System.console().readLine());

                if (comprobadorBomba(mapa, x, y)){
                    System.out.println("Cuidado, hay una mina cerca");
                }
            }
        } catch (NumberFormatException nfe) {
            System.out.println("**ERROR: Introduce un número correcto.");
        } catch (ArrayIndexOutOfBoundsException aiobe) {
            System.out.println("**ERROR: Introduce un número dentro del array");
        }


    }

    public static boolean comprobadorArray(int[][] mapa, int x, int y){

        return (x < 0 || x > FILAS - 1 || y < 0 || y > COLUMNAS - 1);

    }

    public static boolean comprobadorBomba(int[][] mapa, int x, int y){

        boolean bomba = false;

        if (!comprobadorArray(mapa, x, y)) {
            if (mapa[x][y] == 2) {
                bomba = true;
                System.out.println("¡BOOOM! Lo siento, has perdido");
                System.exit(0);
            } else if(mapa[x][y] == 4){
                System.out.println("¡ENHORABUENA! ¡Has encontrado el tesoro!\n");
                mostrarMapa(mapa, true);
                System.exit(0);
            }else {
                mapa[x][y] = 1;

                for (int i = x-1; i <= x+1; i++) {
                    for (int j = y-1; j <= y+1; j++) {
                        if (!comprobadorArray(mapa, i, j)  && mapa[i][j] == 2) {
    //                        mapa[i][j] = 1;
                            bomba = true;
                        }
                    }
                }
            }
        }
        return bomba;
    }

    public static int[] generador(){
        return (new int[]{(int) (Math.random() *FILAS), (int) (Math.random() *COLUMNAS)});
    }
    
    public static void mostrarMapa(int[][] mapa, boolean ganado){
        for (int i = mapa.length-1; 0 <= i ; i--) {
            System.out.printf("%d |", i);
            for (int j = 0; j < mapa[0].length; j++) {
                if (mapa[i][j] == 1) {
                    System.out.print(" X");
                } else if (mapa[i][j] == 2) {
                    if (ganado) {
                        System.out.print(" *");
                    }
                } else if (mapa[i][j] == 4) {
                    if (ganado) {
                        System.out.print(" €");
                    }
                } else{
                    System.out.print("  ");
                }
            }
            System.out.print("\n");
        }
        System.out.print("   ");
        for (int i = 0; i < mapa[0].length; i++) {
            System.out.print("--");
        }
            System.out.print("\n    ");
        for (int i = 0; i < mapa[0].length; i++) {
            System.out.print(i +" ");
        }
    }
}
