public class Main {
    public static void main(String[] args) {
        int[] vector = new int[10];
        System.out.println("Por favor, introduzca 10 números enteros.");
        System.out.println("Pulse la tecla INTRO después de introducir cada número.");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = Integer.parseInt(System.console().readLine());
        }
        System.out.println("\n\nLos números introducidos, al revés, son los siguientes:");
        for (int i = vector.length-1; 0 <= i ; i--) {
            System.out.printf("%d ", vector[i]);
        }
    }
}
