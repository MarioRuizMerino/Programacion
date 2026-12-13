package clases ;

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

    private static final int[][] DIRECCIONES = { {-1, 0}, {1, 0}, {0, -1}, {0,1} };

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


    private boolean checkCoordenadas(int fila, int col){

        boolean dentro = true;

        if (!(fila >= 0 && fila <= getDimension()-1 && col >= 0 && col <= getDimension()-1)){
            dentro = false;
//            throw new IllegalArgumentException("**ERROR: Coordenada fuera del tablero");
        }
        return dentro;
    }


    private boolean checkCoordenadas(Coordenada coordenada){

        return checkCoordenadas(coordenada.getFila(), coordenada.getColumna());
    }

    private boolean esVacia(int fil, int col){

        checkCoordenadas(fil, col);

        return ( tablero[fil][col]  == VACIO ) ;
    }

    private void colocarFicha(int fil, int col){
        if (esVacia(fil, col)){
            this.tablero[fil][col] = (int) (Math.random() * (COLORES.length - 1) + 1 );
        }
    }

    private void colocarFicha(Coordenada coordenada){

        colocarFicha(coordenada.getFila(), coordenada.getColumna());
    }

    /**
     * Rellenar huecos.
     */
    public void rellenarHuecos(){

        for (int i = 0 ; i < this.tablero.length ; i++) {
            for (int j = 0 ; j < this.tablero[0].length ; j++) {
                if (this.tablero[i][j] == VACIO) {
                    this.tablero[i][j] = (int) (Math.random() * (COLORES.length - 1) + 1 ) ;
                }
            }
        }

    }


    private void dibujarLinea(String ladoIzq, String ladoDer){
        System.out.printf("    %s", ladoIzq) ;

        for (int i = 0 ; i < this.tablero.length ; i++) {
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
        for (int i = 0 ; i < this.tablero.length ; i++) {
            System.out.printf("%s  ", abecedario[i]) ;
        }
        System.out.println() ;

        dibujarLinea("\u250C", "\u2510") ;

        for (int i = 0 ; i < this.tablero.length ; i++) {
            System.out.printf(" %2d \u2502", i+1) ;
            for (int j = 0 ; j < this.tablero[0].length ; j++) {
                System.out.printf(" %s ", (this.tablero[i][j] == VACIO)?SIMBOLO_VACIO + RESET:COLORES[this.tablero[i][j]] + SIMBOLO_FICHA + RESET) ;
            }
            System.out.println("\u2502") ;
        }

        dibujarLinea("\u2514", "\u2518") ;

    }


    private int obtenerFicha(int fila, int columna){

        checkCoordenadas(fila, columna);

        return (this.tablero[fila][columna]) ;

    }

    private int obtenerFicha(Coordenada coordenada){

        return (obtenerFicha(coordenada.getFila(), coordenada.getColumna())) ;

    }

    private boolean sonAdyacentes(Coordenada coor1, Coordenada coor2){

        boolean adyadence = false;

        for(int[] direccion : DIRECCIONES){
            if (coor1.getColumna() == (coor2.getColumna() + direccion[1]) && coor1.getFila() == coor2.getFila() + direccion[0]){
                adyadence = true;
            }
        }

        return  adyadence;
    }

    protected void intercambiarFichas(Coordenada coor1, Coordenada coor2){

        int temp;

        checkCoordenadas(coor1);
        checkCoordenadas(coor2);

        if (sonAdyacentes(coor1, coor2)){

            temp = this.tablero[coor1.getFila()][coor1.getColumna()] ;

            this.tablero[coor1.getFila()][coor1.getColumna()] = this.tablero[coor2.getFila()][coor2.getColumna()] ;
            this.tablero[coor2.getFila()][coor2.getColumna()] = temp ;

        } else {
            throw new IllegalArgumentException("**ERROR: Las fichas no son adyacentes");
        }
    }

    private boolean[][] detectarCombinacionesHorizontales(){

        boolean[][] detectado = new boolean[this.tablero.length][this.tablero[0].length];

        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[0].length; j++) {
                if (checkCoordenadas(i, j) &&
                    checkCoordenadas(i, j-1) &&
                    checkCoordenadas(i, j+1) &&
                    this.tablero[i][j] != VACIO &&
                    this.tablero[i][j] == this.tablero[i][j-1] &&
                    this.tablero[i][j] == this.tablero[i][j+1]) {
                    detectado[i][j] = true;
                    detectado[i][j-1] = true;
                    detectado[i][j+1] = true;
                }
            }
        }
        return detectado;
    }

    private boolean[][] detectarCombinacionesVerticales(){

        boolean[][] detectado = new boolean[this.tablero.length][this.tablero[0].length];

        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[0].length; j++) {
                if (checkCoordenadas(i, j) &&
                    checkCoordenadas(i-1, j) &&
                    checkCoordenadas(i+1, j) &&
                    this.tablero[i][j] != VACIO &&
                    this.tablero[i][j] == this.tablero[i-1][j] &&
                    this.tablero[i][j] == this.tablero[i+1][j]) {
                    detectado[i][j] = true;
                    detectado[i-1][j] = true;
                    detectado[i+1][j] = true;
                }
            }
        }
        return detectado;
    }

    private boolean[][] detectarCombinaciones(){

        boolean[][] detectado = new boolean[this.tablero.length][this.tablero[0].length];
        boolean[][] vertical = detectarCombinacionesVerticales();
        boolean[][] horizontal = detectarCombinacionesHorizontales();

        for (int i = 0; i < detectado.length; i++) {
            for (int j = 0; j < detectado[0].length; j++) {
                if (vertical[i][j] || horizontal[i][j]) {
                    detectado[i][j] = true;
                }
            }
        }
        return detectado;
    }

    private int eliminarFichas(boolean[][] detectado){

        int fichas = 0;

        for (int i = 0; i < detectado.length; i++) {
            for (int j = 0; j < detectado[0].length; j++) {
                if (detectado[i][j]) {
                    this.tablero[i][j] = VACIO;
                    fichas++;
                }
            }
        }
        return fichas;
    }

    public int resolverCombinaciones(){

        int num;
        int numTot = 0;

        do {

        num = eliminarFichas(detectarCombinaciones());
        aplicarGravedad();
        numTot += num;

        } while (num != 0);

        return numTot;
    }

    private void aplicarGravedad(){

        boolean fin;
        int dim = getDimension();

        do{
            fin = true;
            for (int i = dim-1 ; 0 <= i; i--) {
                for (int j = dim-1; 0 <= j; j--) {
                    if (this.tablero[i][j] == VACIO) {
                        fin = false;
                        if (checkCoordenadas(i-1, j)) {
                            this.tablero[i][j] = this.tablero[i-1][j];
                            this.tablero[i-1][j] = VACIO;
                        } else {
                            this.tablero[i][j] = (int) (Math.random() * (COLORES.length - 1) + 1 ) ;
                        }
                    }
                }
            }
        } while (!fin);
    }

}
