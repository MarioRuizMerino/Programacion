package clases ;

public class Partida {

    private static final String TITULO = "CHROMATCH";
    private static final int PUNTOS_FICHA = 10 ;

    private String nombre ;
    private int puntuacion ;
    private Tablero tablero ;
    private int objetivo;
    private int movimientosRestantes;
    private int movimientosMaximos;

    public Partida(String nombre, int dimension, int objetivo, int movimientosMaximos) {

        this.nombre = nombre ;
        this.tablero = new Tablero(dimension) ;

        if (objetivo < 0 || movimientosMaximos < 0){
            throw  new IllegalArgumentException("No puedes introducir números menores de 0") ;
        }
        this.objetivo = objetivo ;
        this.movimientosMaximos = movimientosMaximos ;
        this.movimientosRestantes = movimientosMaximos ;

        tablero.rellenarHuecos() ;
        this.tablero.resolverCombinaciones();
        this.puntuacion = 0 ;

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
        for (int i = 0 ; i < this.tablero.getDimension() ; i++) {
            System.out.print("\u2500\u2500\u2500") ;
        }

        System.out.println() ;
        tablero.mostrarTablero() ;

        System.out.print("  ") ;
        for (int i = 0 ; i < this.tablero.getDimension()/2 ; i++) {
            System.out.print("  ") ;
        }
        System.out.printf("%s %04d\n", this.nombre, this.puntuacion);

        System.out.print("\n    ") ;
        for (int i = 0; i < getDimension()*3+2 ; i++) {
            System.out.printf("%s", puntuacion>(objetivo*i/((getDimension()*3+2)))? "\033[32m\u2588\033[0m" : "\u2591");
        }

        System.out.print("\n    ") ;
        for (int i = 0; i < getDimension()*3+2 ; i++) {
            System.out.printf("%s", movimientosRestantes>(i*((getDimension()*3+2))/movimientosMaximos)? "\033[38;5;214m\u2588\033[0m" : "\u2591");
        }
        System.out.println(movimientosRestantes);

    }

    public int getDimension() {
        return this.tablero.getDimension() ;
    }

    public int realizarMovimiento(Coordenada coor1, Coordenada coor2){

        this.tablero.intercambiarFichas(coor1, coor2);

        int fichas = this.tablero.resolverCombinaciones();

        this.puntuacion = this.puntuacion + fichas * PUNTOS_FICHA ;

        if (fichas >=1){
            this.movimientosRestantes--;
        }

        return fichas;
    }

    public boolean haGanado(){
        return (this.puntuacion >= this.objetivo);
    }

    public boolean haFinalizado(){
        return (haGanado() || this.movimientosRestantes == 0);
    }
}
