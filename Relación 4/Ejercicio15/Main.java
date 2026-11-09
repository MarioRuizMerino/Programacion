public class Main {
    public static void main(String[] args) {

        int num;
        int num1;
        int min;
        int max;

        System.out.print("Introduzca un número entero: ");
        num = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca otro número distinto al anterior: ");
        num1 = Integer.parseInt(System.console().readLine());

        if (num == num1) {
            System.out.println("Números no válidos, deben ser distintos");
        } else if (num < num1) {
            System.out.println(test(num, num1));
        } else {
            System.out.println(test(num1, num));

        }

    }

    private static String test(int menor, int mayor){

        String total = "";

        for(int i=menor; i<=mayor; i+=7){
            total = total + i + " ";
        }

        return String.format(total);
    }
}
