public class Main {
    public static void main(String[] args) {

        int num = 0;
        int total = 1;

        System.out.print("Por favor, introduzca un número entero: ");
        num = Integer.parseInt(System.console().readLine());

        if (num == 0){}else {
            for (int i = 1; i <= num; i++) {
                total = total*i;
            }
        }

        System.out.printf("%d! = %d", num, total);

    }
}
