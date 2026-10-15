public class Ejercicio15 {
    public static void main(String[] args) {
        System.out.print("Introduce un número entero: ");
        int num =  Integer.parseInt(System.console().readLine());
        System.out.printf("El último dígito del número introducido es el %d", num%10);
    }
}
