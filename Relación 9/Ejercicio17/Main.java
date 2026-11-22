import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        int[] vector = new int[15];
        int[] vector1 = new int[15];

        try {
            System.out.println("Vaya introduciendo números enteros y pulsando INTRO: ");
            for (int i = 0; i < vector.length; i++) {
                vector[i] = Integer.parseInt(System.console().readLine());
            }

            System.out.println("\n");

            vector1[0] = vector[14];
            System.out.print(vector1[0] + " ");
            for (int i = 1; i < vector.length; i++) {
                vector1[i] = vector[(i-1)];
                System.out.print(vector1[i] + " ");
            }
        } catch (NumberFormatException nfe){
            System.out.println("**ERROR: Introduce un número entero");
        }
    }
}
