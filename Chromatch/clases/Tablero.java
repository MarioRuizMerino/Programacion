package clases ;

import java.util.Locale;

/**
 * The type Tablero.
 */
public class Tablero {

    private static final int VACIO = 0 ;

    private static final String SIMBOLO_FICHA = "\u25CF" ;
    private static final String SIMBOLO_VACIO = "\u25A1" ;

    private static final String RESET = "\u001B[0m" ;
    private static final String BORRAR = "\u001B[H\u001B[2J" ;

    private static final String[] COLORES = {"\u001B[90m", "\u001B[91m",
            "\u001B[94m", "\u001B[92m", "\u001B[93m", "\u001B[95m"} ;

    private int[][] tablero ;

    /**
     * Instantiates a new Tablero.
     *
     * @param dimension the dimension
     */
    public Tablero(int dimension){

        if ((dimension >= 5)  && (dimension <= 10)) {
            this.tablero = new int[dimension][dimension] ;
        } else {
            throw new IllegalArgumentException("**Error: la dimensión del tablero debe estar comprendida entre 5 y 10.") ;
        }
    }


    /**
     * Get dimension int.
     *
     * @return the int
     */
    public int getDimension(){
        return tablero.length ;
    }

    private int getFila(String coordenada){
        return Integer.parseInt(coordenada.substring(1));
    }

    private int getColumna(String coordenada){
        return coordenada.toUpperCase().charAt(0) - 'A' + 1 ;
    }

    private void checkCoordenadas(int fila, int col){

        if (!(fila > 0 && fila <= getDimension() && col > 0 && col <= getDimension())){
            throw new IllegalArgumentException("**ERROR: Coordenada incorrecta");
        }
    }


    private boolean checkCoordenadas(String coordenada){

        int letra;
        int num ;

        letra = coordenada.toUpperCase().charAt(0) - 'A' + 1 ;
        num = Integer.parseInt(coordenada.substring(1)) ;


        return (letra > 0 && letra <= getDimension() && num > 0 && num <= getDimension());
    }

    private boolean esVacia(String coordenada){

//        if (!checkCoordenadas(coordenada)){
//            throw new IllegalArgumentException("**ERROR: Coordenada incorrecta");
//        }
        checkCoordenadas(getFila(coordenada), getColumna(coordenada));

        return ( tablero[coordenada.toUpperCase().charAt(0) - 'A' + 1][Integer.parseInt(coordenada.substring(1))]  == 0 ) ;
//      return ( checkCoordenadas(coordenada)? tablero[coordenada.toUpperCase().charAt(0) - 'A' + 1][Integer.parseInt(coordenada.substring(1))]  == 0  : throw new IllegalArgumentException("**ERROR: Coordenada incorrecta") ) ;
    }


    /**
     * Rellenar huecos.
     */
    public void rellenarHuecos(){

        for (int i = 0 ; i < tablero.length ; i++) {
            for (int j = 0 ; j < tablero[0].length ; j++) {
                if (this.tablero[i][j] == VACIO) {
                    this.tablero[i][j] = (int) (Math.random() * (COLORES.length - 1) + 1 ) ;
                }
            }
        }

    }


    private void dibujarLinea(String ladoIzq, String ladoDer){
        System.out.printf("    %s", ladoIzq) ;

        for (int i = 0 ; i < tablero.length ; i++) {
            System.out.print("\u2500\u2500\u2500") ;
        }

        System.out.println(ladoDer) ;
    }

    /**
     * Mostrar tablero.
     */
    public void mostrarTablero(){

        final String[] abecedario = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"} ;

        System.out.print("      ") ;
        for (int i = 0 ; i < tablero.length ; i++) {
            System.out.printf("%s  ", abecedario[i]) ;
        }
        System.out.println() ;

        dibujarLinea("\u250C", "\u2510") ;

        for (int i = 0 ; i < tablero.length ; i++) {
            System.out.printf(" %2d \u2502", i+1) ;
            for (int j = 0 ; j < tablero[0].length ; j++) {
                System.out.printf(" %s ", (this.tablero[i][j] == VACIO)?SIMBOLO_VACIO + RESET:COLORES[this.tablero[i][j]] + SIMBOLO_FICHA + RESET) ;
            }
            System.out.println("\u2502") ;
        }

        dibujarLinea("\u2514", "\u2518") ;

    }

    private int obtenerFicha(String coordenada){

        checkCoordenadas(getFila(coordenada), getColumna(coordenada));

        return (tablero[getFila(coordenada)][getColumna(coordenada)]) ;

    }
}
