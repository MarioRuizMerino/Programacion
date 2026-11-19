package clases.Enemigos;
import clases.Personaje;

public class Enemigo extends Personaje{

    private int puntos;

    public Enemigo(String nombre, int resistencia, int puntos){
        super(nombre, resistencia);
        this.puntos = puntos;
    }

    public int getPuntos() {
        return puntos;
    }

    @Override
    public String toString() {

        String v2 = "";

        for (int i = 0; i < 10; i++) {
            if((this.getEnergia()*100/40) >= i){
                v2 = v2 + "\033[32m\u2593\033[0m";
            }else{
                v2 = v2 + "\033[32m\u2591\033[0m";
            }
        }
        return String.format("%s | %s | %06d$",this.getNombre(), v2, puntos) ;
    }
}
