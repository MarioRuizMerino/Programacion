package clases;

public class Investigador extends Personaje {

    private int cargas;
    private int botiquines;
    private int puntuacion;
    private int fantasmasCapturados;
    private static final int ENERGIA = 100;


    public Investigador(String nombre){
        super(nombre, ENERGIA);
        cargas = 8;
        botiquines = 2;
        puntuacion = 0;
        fantasmasCapturados = 0;
    }

    public int getCargas() {
        return cargas;
    }



    public int getBotiquines() {
        return botiquines;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getFantasmasCapturados() {
        return fantasmasCapturados;
    }

    public boolean gastarCarga(){
        boolean valor = false;
        if (this.cargas > 0){
            this.cargas--;
            valor = true;
        }
        return valor;
    }

    public void recargar(int cantidad){
        if (cantidad > 0){
            this.cargas += cantidad;
        }
    }

    public boolean usarBotiquin(){
        boolean valor = false;

        if (this.botiquines > 0 && (this.getEnergia() != this.getEnergiaMaxima())){

            this.botiquines--;
            this.recuperarEnergia(30);
            valor = true;

        }
        return valor;
    }

    public void agregarBotiquin(int cantidad){
        if (cantidad > 0){
            this.botiquines += cantidad;
        }
    }

    public void sumarPuntos(int puntos){
        if (puntos > 0){
            this.puntuacion += puntos;
        }
    }

    public boolean gastarPuntos(int puntos){
        boolean valor = false;
        if (puntos > 0 && this.puntuacion > puntos){
            this.puntuacion -= puntos;
            valor = true;
        }
        return valor;
    }

    public void registrarCaptura(){
        this.fantasmasCapturados++;
    }

    @Override
    public int atacar() {
        return ((super.tirarDado())*5);
    }

    @Override
    public String toString() {
        final String v1 = "\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550";
        String v2 = "";

        for (int i = 0; i < 10; i++) {
            if(this.getEnergia()>=(i*10)){
                v2 = v2 + "\033[31m\u2665\033[0m";
            }else{
                v2 = v2 + "\u00B7";
            }
        }

        return String.format("\u2554%s\u2557\n" + "\u2551 %-20s%s \u2551\n" +
                "\u2551 %-24s%06d \u2551\n" + "\u2551 %-24s%06d \u2551\n" +
                "\u2551 %-24s%06d \u2551\n" + "\u2551 %-24s%06d \u2551\n" +
                "\u255A%s\u255D", v1, "Energía:", v2, "Cargas disponibles:", this.cargas, "Botiquines:",
                this.getBotiquines(), "Puntuación:", this.puntuacion, "Fantasmas capturados:", this.fantasmasCapturados, v1);
    }
}
