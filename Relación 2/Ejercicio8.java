public class Ejercicio8 {
    public static void main(String[] args) {
        System.out.print("Introuce la longitud de la base (cm): ");
            float b = Float.parseFloat(System.console().readLine());
            System.out.print("Introuce la altura (cm): ");
            float h = Float.parseFloat(System.console().readLine());
            System.out.printf("El área de un triángulo es: %.1f cm\u00B2", b*h/2);
    }
}
