public class Ejercicio19 {
    public static void main(String[] args) {
        System.out.print("Nota del primer examen: ");
        Float num1 = Float.parseFloat(System.console().readLine());
        System.out.print("Nota del segundo examen: ");
        Float num2 = Float.parseFloat(System.console().readLine());

        Float media = (num1 + num2) / 2;

        if (media >= 5) {
            System.out.printf("Tu nota en programación es %.1f", media);
        } else {
            System.out.print("¿cuál ha sido el resultado de la recuperación? (apto/no apto): ");
            String apto = System.console().readLine();
            if (apto.toLowerCase().equals("apto")) {
            System.out.printf("Tu nota en programación es 5");
            } else if (apto.toLowerCase().equals("no apto")) {
            System.out.printf("Tu nota en programación es %.1f", media);
            } else {
            System.out.printf("Algo ha fallado");
            }
        }
    }
}
