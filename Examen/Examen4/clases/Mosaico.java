package clases;

public class Mosaico {

    private int dimension ;
    private int[][] piezas ;

    public Mosaico(int dimension) {

        if (dimension>=3) {
            this.dimension = dimension ;
            this.piezas = new int[dimension][dimension] ;
            rellenarMosaico() ;
        }else {
            throw new IllegalArgumentException("**ERROR: La dimensión mínima es 3") ;
        }
    }



    private void rellenarMosaico(){

        int cont = 1 ;

        for (int i = 0; i < this.dimension; i++) {
            for (int j = 0; j < this.dimension; j++) {
                this.piezas[i][j] = cont++ ;
            }
        }
    }

    public int getDimension() {
        return this.dimension;
    }

    public void rotarFila(int fil, int dir){

        if (checkCoordenadas(fil, dimension-1)){

            if (dir==1){
                int pos = this.piezas[fil][dimension-1] ;

                for (int i = dimension-1; 0 < i ; i--) {
                    this.piezas[fil][i] = this.piezas[fil][i-1] ;
                }
                this.piezas[fil][0] = pos ;

            } else if (dir== 0) {

                int pos = this.piezas[fil][0] ;

                for (int i = 0 ; i < dimension-1 ; i++) {
                    this.piezas[fil][i] = this.piezas[fil][i+1] ;
                }
                this.piezas[fil][dimension-1] = pos ;

            } else{
                throw new IllegalArgumentException("**ERROR: La dirección no es válida") ;
            }
        } else{
            throw new IndexOutOfBoundsException("**ERROR: La fila no es válida") ;
        }
    }

    public void rotarColumna(int col, int dir){

        if (checkCoordenadas(dimension-1, col)) {

            if (dir == 1) {
                int pos = this.piezas[dimension - 1][col];

                for (int i = dimension - 1; 0 < i; i--) {
                    this.piezas[i][col] = this.piezas[i - 1][col] ;
                }
                this.piezas[0][col] = pos ;

            } else if (dir== 0) {

                int pos = this.piezas[0][col];

                for (int i = 0; i < dimension - 1; i++) {
                    this.piezas[i][col] = this.piezas[i + 1][col] ;
                }
                this.piezas[dimension - 1][col] = pos ;

            } else{
                throw new IllegalArgumentException("**ERROR: La dirección no es válida") ;
            }
        } else{
            throw new IndexOutOfBoundsException("**ERROR: La columna no es válida") ;
        }
    }



    public void rotarRegion(int fil, int col){

        int pos ;

        if (checkCoordenadas(fil, col) && checkCoordenadas(col+1, fil+1)){

            pos = this.piezas[fil+1][col] ;

            this.piezas[fil+1][col] = this.piezas[fil+1][col+1] ;
            this.piezas[fil+1][col+1] = this.piezas[fil][col+1] ;
            this.piezas[fil][col+1] = this.piezas[fil][col] ;
            this.piezas[fil][col] = pos ;

        } else{
            throw new IndexOutOfBoundsException("**ERROR: La región no es válida") ;
        }

    }

    public Mosaico copiar (){
        Mosaico copia = new Mosaico(dimension);

        for (int i = 0; i < this.dimension; i++) {
            for (int j = 0; j < this.dimension; j++) {
                copia.piezas[i][j] = this.piezas[i][j] ;
            }
        }

        return copia ;
    }

    public int contarCoincidencias(Mosaico mosaico){

        int iguales = 0;
        if (this.piezas.length == mosaico.dimension){

            for (int i = 0; i < dimension; i++) {
                for (int j = 0; j < dimension; j++) {
                    if (this.piezas[i][j] == mosaico.piezas[i][j]){
                        iguales++ ;
                    }
                }
            }
        } else{
            throw new IllegalArgumentException("**ERROR: Las dimensiones de los dos mosaicos son diferntes") ;
        }
        return iguales;
    }


    @Override
    public String toString() {

        String imprimir = "   " ;

        for (int i = 0; i < this.dimension; i++) {
            imprimir = imprimir + String.format("   %d", i) ;
        }

        imprimir = imprimir + "\n   \u250C" ;

        for (int i = 0; i < this.dimension; i++) {
            imprimir = imprimir + String.format("\u2500\u2500\u2500\u2500") ;
        }

        imprimir = imprimir + "\u2510\n" ;

        for (int i = 0; i < this.dimension; i++) {
            imprimir = imprimir + String.format(" %d \u2502", i);
            for (int j = 0; j < this.dimension; j++) {
                imprimir = imprimir + String.format(" %02d ",this.piezas[i][j]) ;
            }
            imprimir = imprimir + "\u2502\n" ;
        }

        imprimir = imprimir + "   \u2514" ;

        for (int i = 0; i < this.dimension; i++) {
            imprimir = imprimir + String.format("\u2500\u2500\u2500\u2500") ;
        }

        imprimir = imprimir + "\u2518" ;

        return imprimir;
    }

    private boolean checkCoordenadas(int fil, int col){
        return (fil >= 0 && fil < dimension && col >=0 && col < dimension) ;
    }

}
