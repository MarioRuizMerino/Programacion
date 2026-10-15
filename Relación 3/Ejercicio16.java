public class Ejercicio16 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero (de 5 cifras como máximo): ");
        String num = System.console().readLine();

        System.out.printf("El pimer dígito del número introducido es el %s", num.charAt(0));
    }
}
