package clases ;

public class Partida {

    private static final String TITULO = "CHROMATCH";

    private String nombre ;
    private int puntuacion ;
    private Tablero tablero ;

    public Partida(String nombre, int dimension) {

        this.nombre = nombre ;
        this.tablero = new Tablero(dimension) ;
        this.puntuacion = 0 ;

        tablero.rellenarHuecos() ;

    }

    public void mostrar(){

        int dimension = this.tablero.getDimension() * 3 ;
        int espaciosTitulo = 4 + ((dimension - TITULO.length()) / 2);

        System.out.print(" ") ;
        System.out.printf("%s", " ".repeat(espaciosTitulo));
//        for (int i = 0 ; i < espaciosTitulo ; i++) {
//            System.out.print(" ") ;
//        }
        System.out.println("\033[1mCHROMA\033[92mTCH\033[0m") ;

        System.out.print("     ") ;
        for (int i = 0 ; i < tablero.getDimension() ; i++) {
            System.out.print("\u2500\u2500\u2500") ;
        }

        System.out.println() ;
        tablero.mostrarTablero() ;

        System.out.print("  ") ;
        for (int i = 0 ; i < tablero.getDimension()/2 ; i++) {
            System.out.print("  ") ;
        }
        System.out.printf("%s %04d\n", nombre, puntuacion);

    }

    public int getDimension() {
        return this.tablero.getDimension() ;
    }

    public void realizarMovimiento(Coordenada coor1, Coordenada coor2){
        this.tablero.intercambiarFichas(coor1, coor2);
    }

    public int resolverCombinaciones(){
        return tablero.resolverCombinaciones();
    }
}
