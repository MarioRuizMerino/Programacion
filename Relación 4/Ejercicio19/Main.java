public class Main {
    public static void main(String[] args) {

        boolean esPrimo = true;
        int num = 2;

        System.out.println("Números primos entre 2 y 100:");

        for (int i = 2; i <= 100; i++) {
            esPrimo = true;

            for (int j = 0; 1 < i-1+j; j--) {
                if(i%(i+j-1) == 0){
                    esPrimo = false;
                }
            }
            if (esPrimo){
                System.out.print(i + " ");
            }
        }

    }
}
