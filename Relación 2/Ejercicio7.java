public class Ejercicio7 {
    public static void main(String[] args) {
        System.out.println("Área de un rectángulo");
        System.out.println("---------------------");
        System.out.print("Introuce la longitud de la base (cm): ");
        float b = Float.parseFloat(System.console().readLine());
        System.out.print("Introuce la altura (cm): ");
        float h = Float.parseFloat(System.console().readLine());
        System.out.printf("El área de un rectángulo es: %.1f cm\u00B2", b*h);
    }
}
