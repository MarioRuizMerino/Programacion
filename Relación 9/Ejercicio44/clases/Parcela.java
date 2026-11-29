package clases;

public class Parcela {

    private TipoTerreno tipo ;
    private Estado estado;
    private int combustible;
    private boolean proximamenteArdiendo;

    Parcela() {

        double porcentaje = Math.random();

        if (porcentaje < 0.55) {
            this.tipo = TipoTerreno.ARBOL;
//            this.combustible = 3;
        } else if (porcentaje < 0.75) {
            this.tipo = TipoTerreno.MATORRAL;
//            this.combustible = 1;
        } else if (porcentaje < 0.85) {
            this.tipo = TipoTerreno.AGUA;
//            this.combustible = 0;
        } else if (porcentaje < 0.95) {
            this.tipo = TipoTerreno.CORTAFUEGOS;
//            this.combustible = 0;
        } else{
            this.tipo = TipoTerreno.ROCA;
//            this.combustible = 0;
        }

        this.estado = Estado.INTACTA;
        this.combustible = this.tipo.combustible();
        this.proximamenteArdiendo = false;

    }

    public boolean esCombustible(){
        return this.combustible > 0;
    }

    public boolean estaIntacta(){
        return this.estado == Estado.INTACTA;
    }

    public boolean estaArdiendo(){
        return this.estado == Estado.ARDIENDO;
    }

    public void prender(){
        if (this.combustible !=0 && this.estado == Estado.INTACTA){
            this.estado = Estado.ARDIENDO;
        }
    }

    public void marcarParaArder(){
        this.proximamenteArdiendo = true;
    }

    public void aplicarSiguienteEstado(){
        if (this.proximamenteArdiendo){
            this.prender();
            this.proximamenteArdiendo = false;
        }
    }

    public void consumirTurno(){
        if (this.estado == Estado.ARDIENDO){
            if (this.combustible == 0){
                this.estado = Estado.CALCINADA;
            } else{
                this.combustible--;
            }
        }
    }

    public void crearCortafuegos(){
        this.tipo = TipoTerreno.CORTAFUEGOS;
        this.combustible = 0;
    }

    @Override
    public String toString() {

        return ( " " +  ((this.estado==Estado.INTACTA)?this.tipo:this.estado) + " " );

    }
}
