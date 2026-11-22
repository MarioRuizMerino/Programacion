public class Main {
    public static void main(String[] args) {
        int[] vector = new int[15];

        System.out.println("Array original:");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() * 501);
            System.out.print(vector[i] + " ");
        }
        System.out.println("\nArray cincuerizado:");
        for (int i = 0; i < vector.length; i++) {

            if (vector[i]%5 == 0){
                System.out.print(vector[i] + " ");
            } else{
                vector[i]++;
                i--;
            }
        }
    }
}
