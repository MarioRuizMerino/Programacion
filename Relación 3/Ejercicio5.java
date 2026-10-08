import static java.lang.Math.sqrt;

public class Ejercicio5 {

    public static final float GRAVEDAD = 9.81f;

    public static void main(String[] args) {
        System.out.println("Cálculo del tiempode caída de un objeto");
        System.out.print("Introduce la altura (en metros) desde la que cae el objeto: ");
        float metros = Float.parseFloat(System.console().readLine());

        double tiempo = sqrt(metros*2/GRAVEDAD);

        System.out.printf("El objeto tarda %.2f segundos", tiempo);
    }
}
