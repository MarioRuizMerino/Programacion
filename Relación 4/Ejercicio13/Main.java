public class Main {
    public static void main(String[] args) {

        int num ;
        boolean isPrimo = true;
        System.out.print("Introduzca un número entero: ");
        num = Integer.parseInt(System.console().readLine());

        for(int i = num -1; 1 < i; i--){
            if (num % i == 0) {
                isPrimo = false;
            }
        }

        if (isPrimo) {
            System.out.println("El número es primo");
        } else {
            System.out.println("El número no es primo");
        }
    }
}
