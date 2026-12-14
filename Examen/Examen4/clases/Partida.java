package clases;

public class Partida {

    private static final String RESET = "\033[0m" ;

    private Mosaico original ;
    private Mosaico actual ;
    private int movimientos ;

    public Partida(int dimension){
        this.original = new Mosaico(dimension) ;
        this.actual = this.original.copiar() ;
        movimientos = 0;

        this.actual.rotarFila( (int) (Math.random()* dimension),(int) (Math.random()*2) ) ;
        this.actual.rotarColumna( (int) (Math.random()* dimension), (int) (Math.random()*2) ) ;
        this.actual.rotarRegion( (int) (Math.random()* dimension-1), (int) (Math.random()* dimension-1) ) ;
    }

    public void rotarFila(int fil, int dir){
        movimientos++ ;
        this.actual.rotarFila(fil,dir) ;
    }

    public void rotarColumna(int col, int dir){
        movimientos++ ;
        this.actual.rotarFila(col,dir) ;
    }

    public void rotarRegion(int fil, int col){
        movimientos++ ;
        this.actual.rotarRegion(fil,col) ;
    }

    public float porcentaje(){
        float num = (float) this.actual.contarCoincidencias(original) ;
        float dim = (float) this.actual.getDimension() ;
        return num*100f/(dim*dim) ;
    }

    public boolean resuelto(){

        boolean resuelto = false;

        if (porcentaje() == 100){
            resuelto = true;
        }

        return resuelto;
    }

    public void mostrar(){
        System.out.printf("%s R E L I C %s\n\n", "\u2500".repeat(6), "\u2500".repeat(6));

        System.out.printf("\033[32m%s%s", original , "\033[0m\n");

        if (porcentaje() < 50){
            System.out.printf("\033[31m%s%s\n", actual, RESET);
        } else if (porcentaje() >= 50 && porcentaje() !=100){
            System.out.printf("\033[33m%s%s\n", actual, RESET);
        } else {
            System.out.printf("\033[32m%s%s\n", actual, RESET);
        }

        System.out.printf("\n%-14s: %d", "Movimientos", movimientos);
        System.out.printf("\n%-14s: %.2f%%", "Reconstrucción", porcentaje());

        if (resuelto()){

            System.out.println("\n¡¡Enhorabuena!! Has ganado");
            System.exit(0);

        }

    }

}
