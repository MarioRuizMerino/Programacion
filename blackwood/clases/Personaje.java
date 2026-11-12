package clases;

public class Personaje {

    private String nombre;
    private int energia;
    private final int ENERGIAMAXIMA = 100;

    Personaje(String nombre, int energia) {
        this.nombre = nombre;
        this.energia = energia;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEnergia() {
        return energia;
    }

    public int getEnergiaMaxima() {
        return ENERGIAMAXIMA;
    }

    public int tirarDado(){
        int dado = (int) ((Math.random() * 6)+1);
        System.out.printf("\uD83C\uDFB2 [ %d ]",dado);
        return dado;
    }

    public boolean recibirDano(int cantidad){
        this.energia -= cantidad;
        if(this.energia <= 0){
            this.energia = 0;
        }
        return estaVivo();
    }

    public boolean estaVivo(){
        return (this.energia <= 0);
    }

    protected void recuperarEnergia(int cantidad){
        if(cantidad > 0){
            this.energia += cantidad;
            if(this.energia > ENERGIAMAXIMA){
                this.energia = ENERGIAMAXIMA;
            }
        }
    }

    public int atacar(){
        return (tirarDado()*2);
    }

}