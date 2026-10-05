public class Ejercicio3 {
    public static void main(String[] args) {
        System.out.print("Introduzca la cantidad de euros que quiere convertir: ");
        float eur = Float.parseFloat(System.console().readLine());

        System.out.printf("%.2f euros son %.0f pesetas", eur, eur*166.386);
    }
}
