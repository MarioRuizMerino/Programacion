package clases ;

public class Personaje {

    private String nombre ;
    private int fuerza ;
    private int vida ;


    /**
     * Inicializa el estado del objeto
     * El constructor se invoca/ejecuta cuando creamos o instanciamos un objeto
     * de clase Personaje
     * @param fuerza
     * @param nombre
     * */

    public Personaje(String nombre, int fuerza) {
        this.nombre = nombre ;
        this.fuerza = fuerza ;
        this.vida = 100;
    }


    // Mostrar información por pantalla
    public void mostrarEstado(){
        System.out.printf("Nombre: %s\n", this.nombre);
        System.out.printf("Puntos de ataque: %d\n", this.fuerza);
        System.out.printf("Puntos de vida: %d\n", this.vida);
        System.out.printf("-------------------------------------------");
    }

    /**
     * Reduce la vida del personaje
     * @param puntosDanio
     * */
    public void recibirDanio(int puntosDanio) {
        this.vida -= Math.abs(puntosDanio);
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    /**
     * Aumenta la vida del personaje
     * @param puntosVida
     * */
    public void curar(int puntosVida){
        this.vida += puntosVida;
        if (this.vida > 100) {
            this.vida = 100;
        }
    }

    /**
     * El enemigo recibe tantos puntos de daño como puntos de fuerza
     * como tenga el atacante (objeto que invoca el método atacar)
     * @param enemigo
     * */
    public void atacar(Personaje enemigo){
        enemigo.recibirDanio(this.fuerza);
    }


    /**
     * Sobreescribimos/sobrecargamos el método toString para que devuelva
     * el estado completo de Personaje
     * @return
     * */

    @Override
    public String toString() {
        return String.format("Nombre: %s\nPuntos de ataque: %d\nPuntos de vida: %d\n-------------------------------\n",this.nombre, this.fuerza, this.vida);
    }
}
