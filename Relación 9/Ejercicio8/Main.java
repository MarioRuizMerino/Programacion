public class Main {
    public static void main(String[] args) {
        int[] vector = new int [10];
        float total = 0;
        float media = 0;

        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random()* 100 + 1);
            total = total + vector[i];
            System.out.print(vector[i] + " ");
        }
        media = total/10;
        System.out.println();

        System.out.printf("La media es de %.2f", media);
    }
}
