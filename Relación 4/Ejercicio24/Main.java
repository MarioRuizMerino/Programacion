public class Main {
    public static void main(String[] args) {
        int num ;
        int v = 0;
        int total = 0;

        System.out.print("Introduzca un número entero mayor que 1: ");
        num = Integer.parseInt(System.console().readLine());

        for (int i = 1; i < num; i++) {
            if (i%3 == 0){
                System.out.print(i + " ");
                v++;
                total += i;
            }
        }

        System.out.println("");
        System.out.printf("Desde 1 hasta %d hay %d múltiplos de 3 y suman %d", num, v, total);
    }
}
