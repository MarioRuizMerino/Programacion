package clases;

public class Investigador extends Personaje {

    private int cargas;
    private int botiquines;
    private int puntuacion;
    private int fantasmasCapturados;
    private static final int ENERGIA = 100;


    Investigador(String nombre){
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

    
}
