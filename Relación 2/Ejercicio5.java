public class Ejercicio5 {
    public static void main(String[] args) {
        System.out.print("Introduzca el número de Mb: ");
        float mb = Float.parseFloat(System.console().readLine());

        System.out.printf("%.1fMb son %.1fKb", mb, mb*1024);
    }
}
