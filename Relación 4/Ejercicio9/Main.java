public class Main {
    public static void main(String[] args) {

        System.out.println("\033[1mN PRIMERO NÚMERO DE LA SERIE DE FIBONACCI\033[0m");
        System.out.print("Introduce un número: ");
        int num = Integer.parseInt(System.console().readLine());
        int num1 = 0;
        int num2 = 1;
        int temp = 0;

        for( ; num != 0; num--){
            System.out.print(num1 + " ");
            temp = num1;
            num1 = num1+num2;
            num2 = temp;
        }

    }
}
