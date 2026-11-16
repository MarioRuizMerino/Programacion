/**
 * The type Main.
 */
public class Main {
    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {

        System.out.println("Introduzca 8 números enteros, pulse INTRO después de cada número: ");
        int[] numero = new int[8];

        for (int i = 0; i < numero.length; i++) {
            numero[i] = Integer.parseInt(System.console().readLine());
        }

        System.out.println("\n");

        for (int i = 0; i < numero.length; i++) {
            if (numero[i]%2 == 0){
                System.out.printf("%d par\n",numero[i] );
            } else {
                System.out.printf("%d impar\n",numero[i] );
            }
        }
    }
}
