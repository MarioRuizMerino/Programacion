package clases;

/**
 * The type Guerrero.
 */
public class Guerrero extends JugadorArcade {

    /**
     * Instantiates a new Guerrero.
     *
     * @param nombre the nombre
     */
    public Guerrero(String nombre) {
        super(nombre);
    }

    /**
     * Reduce la cantidad de daño recibido a la mitad antes de aplicarla
     * a la energía. Después aplicamos la misma regla base que hicimos
     * en la clase padre.
     * 0-100.
     * 0-50 1/3
     * 50-100 2/3
     *
     * @param dano the dano
     */
    @Override
    public void recibirDano(int dano){
        int valor = (int) (Math.random() * 101);
        if (valor <= 50){
            dano = dano/3;
        } else {
            dano = (dano*2)/3;
        }
        super.recibirDano(dano) ;
        // super.recibirDano(( (int) (valor<=50)?(dano/3):(dano*2/3)));
    }

}
