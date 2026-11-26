package clases;

import Ejercicio44.clases.TipoTerreno;
import clases.Estado;

public class Parcela {


    private TipoTerreno tipo ;
    private Estado estado;
    private int combustible;
    private boolean proximamenteArdiendo;

    public Parcela(){

        // determinamos el tipo de parcela
        double valor = Math.random();

        if (valor <= 0.55){ this.tipo = TipoTerreno.ARBOL; }
        else if (valor <= 0.75){ this.tipo = TipoTerreno.MATORRAL; }
        else  if (valor <= 0.85){ this.tipo = TipoTerreno.AGUA; }
        else if (valor <= 0.95) { this.tipo = TipoTerreno.CORTAFUEGOS;}
        else{ this.tipo = TipoTerreno.ROCA; }

        this.estado = Estado.INTACTA;
        this.proximamenteArdiendo = false;
    }

}
