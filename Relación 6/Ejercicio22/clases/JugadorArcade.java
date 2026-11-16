package clases;

/**
 * The type Jugador arcade.
 */
public abstract class JugadorArcade {

    private static final int VIDAS = 5;
    private static final int ENERGIA = 100;
    private static final String CORAZON = "\u2764\ufe0f";

    private String nombre;
    private int vidas;
    private int energia;
    private int puntuacion;

    /**
     * Instantiates a new Jugador arcade.
     *
     * @param nombre the nombre
     */
    JugadorArcade(String nombre) {
        this.nombre = nombre;
        this.vidas = VIDAS;
        this.energia = ENERGIA;
        this.puntuacion = 0;
    }

    /**
     * Recibir dano.
     *
     * @param dano the dano
     */
    public void recibirDano(int dano){
        this.energia -= dano;

        if(this.energia <= 0){
            this.vidas--;
            this.energia = 100;
        }

    }

    public void recargarEnergia(int cantidad){
        this.energia += cantidad;
        if(this.energia > 100){
            energia = 100;
        }
    }

    /**
     * Ganar puntos.
     *
     * @param puntos the puntos
     */
    public void ganarPuntos(int puntos){
        this.puntuacion += puntos;
    }

    /**
     * Pacman | ❤️❤️❤️❤️❤️
     */
    public void mostrarPantalla() {

        // nombre
        System.out.printf("%-15s | ", this.nombre);

        // mostramos tantos corazones como vidas
        for (int i=0; i < this.vidas; i++){
            System.out.print(CORAZON);
        }

        // mostramos la puntuación
        System.out.printf(" | %d ptos. |  ", this.puntuacion);

        // mostrar la energia
        for (int i=0; i < ENERGIA; i+=10){
            System.out.print((i<this.energia)?"#":"-");
        }
        System.out.printf("\n\n");
    }

    public boolean sigueJugando() {
        return this.vidas > 0 ;
    }

}
