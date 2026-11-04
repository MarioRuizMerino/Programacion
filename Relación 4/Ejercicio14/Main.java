public class Main {
    public static void main(String[] args) {

        int num;
        System.out.print("Introduzca un número entero positivo: ");
        num = Integer.parseInt(System.console().readLine());
        int total = num;

        for(int i = 1; i < 100; i++) {
            total += i + num;
        }

        System.out.printf("La suma de los 100 números siguientes a %d es %d", num, total);
    }
}
