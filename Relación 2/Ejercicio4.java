public class Ejercicio4 {
    public static void main(String[] args) {
        System.out.print("Introduzca la cantidad de pesetas que quiere convertir: ");
        float pes = Float.parseFloat(System.console().readLine());

        System.out.printf("%.0f pesetas son %.2f euros", pes, pes/166.386);
    }
} 
