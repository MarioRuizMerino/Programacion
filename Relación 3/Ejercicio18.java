public class Ejercicio18 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero (de 5 cifras como máximo): ");
        String num = System.console().readLine();
        StringBuilder strb = new StringBuilder(num);
        String num1 = strb.reverse().toString();

        if (num.equals(num1)) {
            System.out.println("El número introducido \033[1mes capicúa.\033[0m");
        } else {
            System.out.println("El número introducido \033[1mno es \033[0mcapucúa.");
        }
    }
}