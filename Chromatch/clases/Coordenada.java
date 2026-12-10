package clases ;

/**
 * The type Coordenada.
 */
public class Coordenada {

    private int fila  ;
    private int columna  ;


    /**
     * Transforma la coordenada en fila y columna de la matriz; si la coordenada
     * no sigue las condiciones siguientes, emite un IllegalArgumentException.
     * a. Longitud 2 o más
     * b. La columna está representada por una letra entre A-Z
     * c. Recordad que las filas empiezan en 1 en el tablero y en 0 en la matriz
     * d. Se admiten mayúsculas o minúsculas
     * @param coordenada the coordenada
     */
    public Coordenada(String coordenada){

        final String[] abecedario = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"} ;
        String letraA ;
        boolean letraRango = false ;
        int letra = 0 ;
        int num ;
        int num1 ;


        if (coordenada.length() >=2){

            letraA = "" + coordenada.charAt(0) ;

            num1 = Integer.parseInt(String.valueOf(coordenada.substring(1)));

            if ( num1 == 10 ){
                num = num1;
            } else {
                num = Integer.parseInt(String.valueOf(coordenada.charAt(1))) ;
            }


            for (int i = 0 ; i < abecedario.length ; i++) {
                if (letraA.equalsIgnoreCase(abecedario[i])){
                    letra = i ;
                    letraRango = true ;
                }
            }

            if (!letraRango){
                throw new IllegalArgumentException("**ERROR: El carácter en la posición 1 debe ser una letra y estar dentro del rango") ;
            } else if (num < 0){
                throw new IllegalArgumentException("**ERROR: El carácter en la posición 2 debe ser una número entre 1 y la longitud del juego") ;
            }

            this.fila = num-1 ;
            this.columna = letra+1 ;
        }else{
            throw new IllegalArgumentException("**ERROR: La longitud tiene que ser mayor o igual que dos") ;
        }

    }

    public int getColumna() {
        return this.columna-1 ;
    }

    public int getFila() {
        return this.fila ;
    }
}
