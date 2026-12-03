package clases;

public class Memoria {

    Proceso[][] memoria;

    // Constructor de memoria
    public Memoria(int bancos, int bloques) {

        this.memoria = new Proceso[bancos][bloques];

        for (int i = 0; i < bancos; i++) {
            for (int j = 0; j < bloques; j++) {
                this.memoria[i][j] = null;
            }
        }

    }

    public int contarBloquesLibres(){
        int libres = 0;

        for (int i = 0; i < memoria.length; i++) {
            for (int j = 0; j < memoria[0].length; j++) {
                if (memoria[i][j] == null) {
                    libres++;
                }
            }
        }
        return libres;
    }

    public float ocupacion(){
        return (float) (contarBloquesLibres()/ (memoria.length* memoria[0].length));
    }

    public void mostrar(){

        // Mostrar índices:
        System.out.print("      ");
        for (int i = 0; i < memoria[0].length; i++) {
            System.out.printf("%-6d", i);
        }

        // Barra superior
        System.out.print("\n    +-");

        for (int i = 0; i < memoria[0].length; i++) {
            System.out.print("------");
        }
        System.out.println("+");

        // Valores
        for (int i = 0; i < memoria.length; i++) {
            System.out.printf(" %d |  ", i);
            for (int j = 0; j < memoria[0].length-1; j++) {
                if (memoria[i][j] == null) {
                    System.out.printf("%-6s", ".");
                } else {
                    System.out.printf("%-6s", memoria[i][j]);
                }
            }
            if (memoria[i][memoria[0].length-1] == null) {
                System.out.printf("%-6s |\n", ".");
            } else {
                System.out.printf("%-6s |\n", memoria[i][memoria[0].length-1]);
            }
        }

        // Barra inferior
        System.out.print("    +-");

        for (int i = 0; i < memoria[0].length; i++) {
            System.out.print("------");
        }
        System.out.println("+");
    }


    // Te lo voy a comentar lo mejor que pueda, perdón de antemano por el lio
    public void asignar(Proceso proceso){
        // Inicializo las variables para saber si hay algún número libre
        int numLib = 0;
        int numMax = 0;
        int[] posicion = new int[2];
        int cantMem = proceso.getMemoria();

        // Hago el bucle para ver que cual es la máxima posición que
        // está libre, y cuales son sus coordenadas. Guardo ambos valores

        for (int i = 0; i < memoria.length; i++) {
            for (int j = 0; j < memoria[0].length; j++) {
                if (memoria[i][j] == null) {
                    numLib++;
                } else {
                    numLib = 0;
                }
                if (numLib > numMax){
                    numMax = numLib;
                    posicion[0] = i;
                    posicion[1] = j;
                }
                numLib = 0;
            }
        }



        // Esto lo que hace es basado en esos valores, le resta a la posición
        // actual el valor máximo para así obtener la posición en la que empieza
        // la memoria libre
        if (numMax >= cantMem){
            for (int i = 0; i < cantMem ; i++) {
                memoria[posicion[0]][posicion[1]-numMax+1+i] = memoria.getNombre();
            }
        } else{
            System.out.printf("**ERROR: El proceso %s no se puede guardar en memoria\n", memoria.getNombre());
        }

    }

    public void liberar(Proceso proceso){
        for (int i = 0; i < memoria.length; i++) {
            for (int j = 0; j < memoria[0].length; j++) {
                if (memoria[i][j] != null && memoria[i][j].equals(proceso.getNombre())) {
                    memoria[i][j] = null;
                }
            }
        }
    }

    public void mostrarProcesosCargados(){

        Proceso ultimoProceso ;

        System.out.println("Procesos en memoria:");

        for (int i = 0; i < memoria.length; i++) {
            for (int j = 0; j < memoria[0].length; j++) {
                if (memoria[i][j] != null) {
                    ultimoProceso = memoria[i][j];
                }
            }
        }

        for (int i = 0; i < memoria.length; i++) {
            for (int j = 0; j < memoria[0].length; j++) {
                if (memoria[i][j] != null) {
                    if (memoria[i][j] != memoria[i][j-1]) {
                        if (memoria[i][j].equals(ultimoProceso)) {
                            System.out.printf("> %s\n");
                        }
                    }
                }
            }
        }

    }

    public void avanzarCiclo(){
        System.out.println(memoria);
    }

}
