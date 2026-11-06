package clases;

public class Juego {

    JugadorArcade personaje ;

    public Juego(JugadorArcade personaje){
        this.personaje = personaje;
    }
    /**
     * El juego tiene 10 turnos
     * Si el jugador no tiene vidas, el juego acaba inmediatamente
     *
     * En cada turno se genera un valor aleatorio entre 1 y 5 que determinan un evento:
     *
     * 1. Jefe de nivel: intenta inflingir 50 puntos de daño y otorga 400 de recompensa
     * 2. Faso bonus: concede 600 puntos de recompensa sin causar daño
     * 3. Trampo: inflinge 40 puntos de daño sin otorgar puntos
     * 4. Power-up comida: restaura 25 puntos de energía al personaje
     * 5. Enemigos menores: inflinge 20 puntos de daño y otorga 200 de recompensa
     * */
    public void jugar(){

        int valor;
        int turno = 10;

        while ((turno > 0) &&
               (personaje.sigueJugando())){
            valor = (int) ((Math.random() * 5) + 1);

            switch (valor){
                case 1:
                    System.out.println("==== ATAQUE DE JEFE ====");
                    personaje.recibirDano(50);
                    personaje.ganarPuntos(400);
                    break;
                case 2:
                    System.out.println("==== FASE BONUS ====");
                    personaje.ganarPuntos(600);
                    break;
                case 3:
                    System.out.println("==== HAS CAÍDO EN LA TRAMPA ====");
                    personaje.recibirDano(40);
                    break;
                case 4:
                    System.out.println("==== POWER UP ====");
                    personaje.recargarEnergia(25);
                    break;
                case 5:
                    System.out.println("==== ENEMIGOS MENORES ====");
                    personaje.recibirDano(20);
                    personaje.ganarPuntos(200);
                    break;
            }
            personaje.mostrarPantalla();
            System.out.println("PULSA ENTER PARA CONTINUAR...");
            System.console().readLine();
        }
        System.out.println("===============================");
        System.out.println("       G A M E   O V E R       ");
        System.out.println("===============================");
    }

}
