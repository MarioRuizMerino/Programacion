public class Main {
    public static void main(String[] args) {

        System.out.print("Introduce un número y te mostraré su tabla de multiplicar: ");
        int num = Integer.parseInt(System.console().readLine());

        for(int i = 0; i <= 10; i++) {
            System.out.printf("%d x %d = %d\n", num, i, num*i);
        }

    }
}
