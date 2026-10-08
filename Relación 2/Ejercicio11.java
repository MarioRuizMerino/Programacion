public class Ejercicio11 {
    public static final float PI = 3.1415926535897932384626433832795028841971693993751058209749445923078164062862089986280348253421170679f;
    public static void main(String[] args) {
        System.out.println("Volumen de un cono");
        System.out.println("------------------");
        
        System.out.print("Introduzca la altura (cm): ");
        float h = Float.parseFloat(System.console().readLine());
        
        System.out.print("Introduzca el radio de la base (cm): ");
        float r = Float.parseFloat(System.console().readLine());

        float resultado = ((PI*(r*r)*h)/3);

        System.out.printf("EL volumen del cono es de %.10f cm\u00B3 ", resultado);

    }
}
