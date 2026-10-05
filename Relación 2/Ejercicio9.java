public class Ejercicio9 {
    public static void main(String[] args) {
        System.out.print("Introduzca el primer número: ");
        float x = Float.parseFloat(System.console().readLine());
        
        System.out.print("Introduzca el segundo número: ");
        float y = Float.parseFloat(System.console().readLine());
        
        System.out.printf("x = %.1f\n", x);
        System.out.printf("y = %.1f\n", y);
        System.out.printf("x + y = %.1f\n", x+y);
        System.out.printf("x - y = %.1f\n", x-y);
        System.out.printf("x / y = %.10f\n", x/y);
        System.out.printf("x * y = %.1f\n", x*y);
        
    }
}
