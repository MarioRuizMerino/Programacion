package clases;

public class Proceso {

    private static final int MAXIMO_MEMORIA = 8;
    private static final int MAXIMO_CICLOS = 5;

    private String nombre ;
    private int memoria;
    private int ciclos;
    private int ciclosTotales;

    public Proceso(int numero){
        this.nombre = "P" + numero;
        this.memoria = (int) (Math.random() * MAXIMO_MEMORIA);
        this.ciclos = (int) (Math.random() * MAXIMO_CICLOS);
        this.ciclosTotales = ciclos;
    }

    public Proceso(int numero, int memoria, int ciclos) {
        if (memoria >= MAXIMO_MEMORIA || ciclos >= MAXIMO_CICLOS){
            System.out.println("*ERROR: Número demasiado grande");
//            RuntimeException RuntimeException = null;
//            throw RuntimeException;
        } else {
            this.nombre = "P" + numero;
            this.memoria = memoria;
            this.ciclos = ciclos;
            this.ciclosTotales = ciclos;
        }
    }


    public String getNombre() {
        return this.nombre;
    }

    public int getMemoria() {
        return this.memoria;
    }

    public void ejecutar(){
        if (this.ciclos > 0){
            this.ciclos--;
        }
    }

    public boolean finalizado(){
        return this.ciclos <= 0;
    }

    @Override
    public String toString() {
        return String.format("%3s bloques:%d  consumidos:%d quedan:%d (total%d)", nombre, memoria, ciclos, ciclosTotales-ciclos, ciclosTotales);
    }
}
