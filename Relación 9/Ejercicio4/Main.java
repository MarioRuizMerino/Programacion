public class Main {
    public static void main(String[] args) {
        int[] vector = new int[10];
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Introduce un número del 1 al 100: ");
            vector[i] = Integer.parseInt(System.console().readLine());
        }
        for (int i = 0; i < vector.length; i++) {
            System.out.printf("%d ", vector[i]);
        }
    }
}
