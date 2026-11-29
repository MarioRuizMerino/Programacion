package clases;

public class Bosque {

    Parcela mapa[][];

    public Bosque(int filas, int columnas) {

        mapa = new Parcela[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                mapa[i][j] = new Parcela();
            }
        }

    }

    public void generarEcosistema(){
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[0].length; j++) {
                mapa[i][j] = new Parcela();
            }
        }
    }

    public boolean iniciarIncendio(int fil, int col){

        boolean incendio = false;

        if (comprobarCoordenadas(fil, col) &&
            mapa[fil][col].esCombustible()) {
            mapa[fil][col].prender();
            incendio = true;
        }

        return incendio;
    }

    public boolean comprobarCoordenadas(int fil, int col){
        return fil >= 0 && fil < mapa.length && col >= 0 && col < mapa[0].length;
    }

    public void avanzarCiclo(){

        // Propagar
        propagar();
        // Desgastar
        desgastar();
        // Actualizar
        actualizar();

    }

    public void propagar(){
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[0].length; j++) {

                if (this.mapa[i][j].estaArdiendo()){
                    if (comprobarCoordenadas(i+1, j) &&
                        this.mapa[i+1][j].esCombustible()){
                        this.mapa[i+1][j].marcarParaArder();
                    }

                    if (comprobarCoordenadas(i-1, j) &&
                        this.mapa[i-1][j].esCombustible()){
                        this.mapa[i-1][j].marcarParaArder();
                    }

                    if (comprobarCoordenadas(i, j+1) &&
                        this.mapa[i][j+1].esCombustible()){
                        this.mapa[i][j+1].marcarParaArder();
                    }


                    if (comprobarCoordenadas(i, j-1) &&
                        this.mapa[i][j-1].esCombustible()){
                        this.mapa[i][j-1].marcarParaArder();
                    }

                }
            }
        }
    }

    public void desgastar(){
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[0].length; j++) {
                this.mapa[i][j].consumirTurno();
            }
        }
    }

    public void actualizar(){
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[0].length; j++) {
                this.mapa[i][j].aplicarSiguienteEstado();
            }
        }
    }

    public int contarFocosActivos(){

        int parcelas = 0;

        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[0].length; j++) {
                if (this.mapa[i][j].estaArdiendo()) {
                    parcelas++;
                }
            }
        }
        return parcelas;
    }

    public void crearCortafuegos(int fila, int columna){
        if(comprobarCoordenadas(fila, columna) && this.mapa[fila][columna].estaIntacta()){
            this.mapa[fila][columna].crearCortafuegos();
        }
    }

    public void mostrarMapa(){
        System.out.print("   ");

        for (int i = 0; i < mapa.length; i++) {
            System.out.printf("%3d", i);
        }

        System.out.print("\n  +");

        for (int i = 0; i < mapa.length; i++) {
            System.out.print("---");
        }

        System.out.println();
        for (int i = 0; i < mapa.length; i++) {
            System.out.printf("%d | ", i);
            for (int j = 0; j < mapa[0].length; j++) {
                System.out.printf("%3s", mapa[i][j]);
            }
            System.out.println();
        }
    }

    public void mostrarInformeFinal(int ciclos){

        float intacta = 0;
        float calcinada = 0;
        float combustible = 0;

        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[0].length; j++) {
                if (this.mapa[i][j].estaIntacta()) {
                    if (this.mapa[i][j].esCombustible()){
                        combustible++;
                    } else{
                        intacta++;
                    }
                } else {
                    calcinada++;
                }
            }
        }

        System.out.println("=== INFORME FINAL DEL ECOSISTEMA ===");
        System.out.printf("- Duración total del incendio: %d ciclos\n", ciclos);
        System.out.printf("- Superficie calcinada: %.0f parcelas (%.1f%%)\n", calcinada, (calcinada/(intacta+combustible+calcinada))*100);
        System.out.printf("- Bosque intacto: %.0f parcela combustible salvada\n", combustible);
        System.out.printf("- Barreras naturales y artificiales (Agua/Cortafuegos/Roca): %.0f parcelas\n", intacta);
    }
}
