public class Main {
    public static void main(String[] args) {

        int[] vector = new int[20];

        System.out.println("Array original:");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random()*101);
            System.out.printf("%d ", vector[i]);
        }
        System.out.println();
        for (int i = 0; i < vector.length; i++) {

            if (vector[i] % 2 == 0) {

                for (int f = 0; f < vector.length; f++) {
                    if (vector[f] % 2 != 0) {
                        int temp = vector[f];
                        vector[f] = vector[i];
                        vector[i] = temp;
                    }
                }
            }
        }
        System.out.println("Array con los pares al principio:");
        for (int i = 0; i < vector.length; i++) {
            System.out.printf("%d ", vector[i]);
        }
    }
}