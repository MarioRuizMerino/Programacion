public class Main {
    public static void main(String[] args) {

        System.out.println("\033[1mNÚMERO DE DÍGITOS DE UN NÚMERO\033[0m");
        System.out.print("Introduce un número entero: ");
        int num = Integer.parseInt(System.console().readLine());
        int num2 = num;
        int cont = 0;

        if (num == 0) {
            cont++;
        }
        while (num > 0) {
            num = num/10;
            cont++;
        }

        System.out.println("El número " + num2 + " tiene " + cont + " dígitos");

    }
}
