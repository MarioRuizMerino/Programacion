public class Ejercicio26 {
    public static void main(String[] args) {

        String j1;
        String j2;

        System.out.printf("Turno del jugador 1 (introduzca piedra, papel o tijera): ");
        j1 = System.console().readLine();
        System.out.printf("Turno del jugador 2 (introduzca piedra, papel o tijera): ");
        j2 = System.console().readLine();

        if (j1.equalsIgnoreCase(j2)){
            System.out.printf("Empate");
        }
        if (j1.equalsIgnoreCase("papel")){
            if (j2.equalsIgnoreCase("piedra")) {
                System.out.printf("Gana el jugador 1");
            } else if (j2.equalsIgnoreCase("tijera")) {
                System.out.printf("Gana el jugador 2");
            }
        } else if (j1.equalsIgnoreCase("piedra")){
            if (j2.equalsIgnoreCase("tijera")) {
                System.out.printf("Gana el jugador 1");
            } else if (j2.equalsIgnoreCase("papel")) {
                System.out.printf("Gana el jugador 2");
            }
        } else  if (j1.equalsIgnoreCase("tijera")){
            if (j2.equalsIgnoreCase("piedra")) {
                System.out.printf("Gana el jugador 2");
            } else if (j2.equalsIgnoreCase("papel")) {
                System.out.printf("Gana el jugador 1");
            }
        }
    }
}
