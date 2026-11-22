public class Main {
    public static void main(String[] args) {
        int[] vector = new int [10];
        int mayor = 0;

        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random()* 100 + 1);
            System.out.print(vector[i] + " ");
            if (vector[i] > mayor) {
                mayor = vector[i];
            }
        }

        System.out.println();

        System.out.printf("El mayor es: %d", mayor);
    }
}
