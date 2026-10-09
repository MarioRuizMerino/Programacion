import static java.lang.Math.sqrt;

public class Ejercicio8 {
    public static void main(String[] args) {
        System.out.println("Este programa resuelve ecuaciones de segundo grado.");
        System.out.println("ax\u00B2 + bx + c = 0");
        System.out.println("Introduce los valores:");

        System.out.print("a = ");
        float a = Float.parseFloat(System.console().readLine());
        System.out.print("b = ");
        float b = Float.parseFloat(System.console().readLine());
        System.out.print("c = ");
        float c = Float.parseFloat(System.console().readLine());


        float x = (-b-( (float) sqrt(b*b-(4*a*c))))/(2*a);
        float y = (-b+( (float) sqrt(b*b-(4*a*c))))/(2*a);

        float resuelto = (float) sqrt(b*b-(4*a*c));

        if (a == 0 && b== 0 && c== 0) {
            System.out.println("La ecuación tiene infinitas soluciones");
        } else if (resuelto <= 0) {
        System.out.println("Esta ecuación no tiene solución");
        } else if (Float.isNaN(x) || Float.isNaN(y)) {
            System.out.println("Esta ecuación no tiene soluciones reales");
        } else {
            System.out.printf("x1 = %.1f\n",y);
            System.out.printf("x2 = %.1f",x);
        }
    }
}
