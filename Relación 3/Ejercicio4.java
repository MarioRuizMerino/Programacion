public class Ejercicio4 {
    public static void main(String[] args) {
        System.out.println("El programa resuelve ecuaciones de primer grado del tipo ax + b = 0");
        System.out.print("Introduzca el valor de a: ");
        float a = Float.parseFloat(System.console().readLine());
        System.out.print("Ahora introduzca el valor de b: ");
        float b = Float.parseFloat(System.console().readLine());

        if (a == 0 || b== 0) {
            System.out.println("Esta ecuación no tiene solución real");
        } else {
        System.out.printf("x = %.1f", (-b)/a);
        }
    }
}
