import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] vector = new int[10];
        int max = 0;
        int maxv = 0;
        int min = 10000;
        int minv = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Vaya introduciendo números enteros y pulsando INTRO:");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = sc.nextInt();
        }

        for (int i = 0; i < vector.length; i++) {
            if (vector[i] < min){
                min = vector[i];
                minv = i;
            } else if (vector[i] > max) {
                max = vector[i];
                maxv = i;
            }
        }

        System.out.println();
        for (int i = 0; i < vector.length; i++) {
            if (i == minv){
                System.out.printf("%d mínimo\n", vector[i]);
            } else if (i == maxv) {
                System.out.printf("%d máximo\n", vector[i]);
            } else{
                System.out.println(vector[i]);
            }
        }

    }
}
