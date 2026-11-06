package clases;

/**
 * The type Ninja.
 */
public class Ninja extends JugadorArcade {

    /**
     * Instantiates a new Ninja.
     *
     * @param nombre the nombre
     */
    public Ninja(String nombre) {
        super(nombre);
    }

    /**
     * Incrementa la cantidad de puntos obtenida en un 50% extra antes
     * de añadirla a la puntuación acumulada.
     * @param puntos the puntos
     */
    @Override
    public void ganarPuntos(int puntos){
        super.ganarPuntos((int) (puntos*1.5f));
    }
}
