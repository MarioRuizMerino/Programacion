package clases;

/**
 * The type Tablero.
 */
public class Tablero {

    private static final int VACIO = 0;

    private static final String SIMBOLO_FICHA = "\u25CF";
    private static final String SIMBOLO_VACIO = "\u25A1";

    private static final String RESET = "\u001B[0m";
    private static final String BORRAR = "\u001B[H\u001B[2J";

    private static final String[] COLORES = {"\u001B[90m", "\u001B[91m",
            "\u001B[94m", "\u001B[92m", "\u001B[93m", "\u001B[95m"};

    private int[][] tablero;

    /**
     * Instantiates a new Tablero.
     *
     * @param dimension the dimension
     */
    public Tablero(int dimension){

        if ((dimension >= 5)  && (dimension <= 10)) {
            this.tablero = new int[dimension][dimension];
        } else {
            throw new IllegalArgumentException("**Error: la dimensión del tablero debe estar comprendida entre 5 y 10.");
        }
    }

    /**
     * Rellenar huecos.
     */
    public void rellenarHuecos(){

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (this.tablero[i][j] == VACIO) {
                    this.tablero[i][j] = (int) (Math.random() * (COLORES.length - 1) + 1 );
                }
            }
        }

    }

    private void dibujarLinea(String ladoIzq, String ladoDer){
        System.out.printf("   %s", ladoIzq);

        for (int i = 0; i < tablero.length; i++) {
            System.out.print("\u2500\u2500\u2500");
        }

        System.out.println(ladoDer);
    }

    public void mostrarTablero(){

        final String[] abecedario = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

        System.out.print("     ");
        for (int i = 0; i < tablero.length; i++) {
            System.out.printf("%s  ", abecedario[i]);
        }
        System.out.println();

        dibujarLinea("\u250C", "\u2510");

        for (int i = 0; i < tablero.length; i++) {
            System.out.printf(" %d \u2502", i);
            for (int j = 0; j < tablero[0].length; j++) {
                if (this.tablero[i][j] == VACIO) {
                    System.out.printf(" %s ", SIMBOLO_VACIO + RESET);
                } else {
                    System.out.printf(" %s ", COLORES[this.tablero[i][j]] + SIMBOLO_FICHA + RESET);
                }
            }
            System.out.println("\u2502");
        }

        dibujarLinea("\u2514", "\u2518");

    }
}
