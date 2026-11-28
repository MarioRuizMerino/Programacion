public class Main {
    
    private static final int FILAS = 4; 
    private static final int COLUMNAS = 5; 
    private static boolean sigueJugando = false;

    public static void main(String[] args) {

        int[][] mapa = new int[FILAS][COLUMNAS];

        System.out.println("¡BUSCA EL TESORO!");

        juego(mapa);


    }

    public static void juego(int[][] mapa){

        int x;
        int y;

        generarMapa(mapa);

        try {
            do{
                sigueJugando = true;
                System.out.println();
                mostrarMapa(mapa, false);
                System.out.println();
                System.out.print("Coordenada y: ");
                x = Integer.parseInt(System.console().readLine());
                System.out.print("Coordenada x: ");
                y = Integer.parseInt(System.console().readLine());

                if (comprobadorBomba(mapa, x, y)){
                    System.out.println("Cuidado, hay una mina cerca");
                }

            } while(sigueJugando);
        } catch (NumberFormatException nfe) {
            System.out.println("**ERROR: Introduce un número correcto.");
        } catch (ArrayIndexOutOfBoundsException aiobe) {
            System.out.println("**ERROR: Introduce un número dentro del array");
        }
    }

    public static void generarMapa(int[][] mapa){

        int x = (int) (Math.random() * FILAS);
        int y = (int) (Math.random() * COLUMNAS);

        mapa[x][y] = 2;

        do {
            x = (int) (Math.random() * FILAS);
            y = (int) (Math.random() * FILAS);
        } while ((mapa[x][y] == 2));

        mapa[x][y] = 4;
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
                sigueJugando = false;
            } else if(mapa[x][y] == 4){
                System.out.println("¡ENHORABUENA! ¡Has encontrado el tesoro!\n");
                mostrarMapa(mapa, true);
                sigueJugando = false;
            }else {
                mapa[x][y] = 1;

                for (int i = x-1; i <= x+1; i++) {
                    for (int j = y-1; j <= y+1; j++) {
                        if (!comprobadorArray(mapa, i, j)  && mapa[i][j] == 2) {
                            bomba = true;
                        }
                    }
                }
            }
        } else {
            System.out.println("**WARNING: Array fuera de rango");
        }
        return bomba;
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
