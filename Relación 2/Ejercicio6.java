public class Ejercicio6 {
    public static void main(String[] args) {
        System.out.print("Introduzca el número de Kb: ");
        float kb = Float.parseFloat(System.console().readLine());

        System.out.printf("%.1fKb son %.1fMb", kb, kb/1024);
    }
}
