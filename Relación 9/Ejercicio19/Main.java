public class Main {
    public static void main(String[] args) {

        int[] vector = new int[20];
        int[] par = new int[20];
        int[] impar = new int[20];

        System.out.println("Array original:");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random()*101);
            System.out.printf("%d ", vector[i]);
        }
        System.out.println();
        for (int i = 0; i < vector.length; i++) {

            if (vector[i] % 2 == 0) {
                par[i] = vector[i];
            } else {
                impar[i] = vector[i];
            }
        }
        System.out.println("Array con los pares al principio:");
        for (int i = 0; i < par.length; i++) {
            if (par[i] !=0) {
                System.out.printf("%d ", par[i]);
            }
        }
        for (int i = 0; i < impar.length; i++) {
            if (impar[i] != 0) {
                System.out.printf("%d ", impar[i]);
            }
        }
    }
}