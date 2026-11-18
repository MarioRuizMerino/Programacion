public class Main {
    public static void main(String[] args) {
        int[] vector = new int[10];
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() *100 +1);
            System.out.printf("%d ", vector[i]);
        }
    }
}
