package clases;

public class Movil extends Terminal{

    private final float RATA = 0.06f;
    private final float MONO = 0.12f;
    private final float BISONTE = 0.3f;

    private String tarifa;
    private float importeFacturado;

    public Movil(String numero,String tarifa) {
        super(numero);
        this.tarifa = tarifa;
    }

    public void llamar(Movil terminal, int duracion) {
        this.setSegundosConversacion(duracion);
        terminal.setSegundosConversacion(duracion);
        if (this.tarifa.equalsIgnoreCase("RATA")){
            this.importeFacturado += (duracion/60f)*this.RATA;
        } else if (this.tarifa.equalsIgnoreCase("MONO")){
            this.importeFacturado += (duracion/60f)*this.MONO;
        } else if (this.tarifa.equalsIgnoreCase("BISONTE")){
            this.importeFacturado += (duracion/60f)*this.BISONTE;
        }
    }

    @Override
    public String toString() {
        return String.format("Nº %s - %ds de conversación - tarificados %.2f euros", getNumero(), getSegundosConversacion(), this.importeFacturado);
    }

}
