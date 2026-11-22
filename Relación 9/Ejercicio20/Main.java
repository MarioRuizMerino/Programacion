public class Main {
    public static void main(String[] args) {

        int[] vector = new int[20];
        int[] primo = new int[20];
        int[] noPrimo = new int[20];
        int f;

        System.out.println("Array original:");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random()*101);
            System.out.printf("%d ", vector[i]);
        }
        System.out.println();
        for (int i = 0; i < vector.length; i++) {
            if(comprobacion(vector[i])){
                primo[i] = vector[i];
            } else {
                noPrimo[i] = vector[i];
            }
        }
        System.out.println("Array con los primos al principio:");
        for (int i = 0; i < primo.length; i++) {
            if (primo[i] !=0) {
                System.out.printf("%d ", primo[i]);
            }
        }
        for (int i = 0; i < noPrimo.length; i++) {
            if (noPrimo[i] != 0) {
                System.out.printf("%d ", noPrimo[i]);
            }
        }
    }

    private static boolean comprobacion(int numero){

        boolean noPrimo = true;
        int f = numero-1;

        while (f>1){
            if (numero%f == 0){
                noPrimo = false;
            }
                f--;
        }
        return noPrimo;
    }

}