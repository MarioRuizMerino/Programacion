public class Ejercicio17 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entero (de 5 cifras como máximo): ");
        String num = System.console().readLine();

        System.out.printf("El número introducido tiene %d dígitos", num.length());
    }
}
