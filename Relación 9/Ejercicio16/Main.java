public class Main {

    private static final String[] MESES = {"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};

   public static void main(String[] args) {

        int[] temperatura = new int[12];

        for (int i = 0; i < temperatura.length; i++) {
            System.out.printf("Introduzca la temperatura media de %s: ", MESES[i]);
            temperatura[i] = Integer.parseInt(System.console().readLine());
        }
        System.out.println();

        for (int i = 0; i < temperatura.length; i++) {
            System.out.printf("%10s |", MESES[i]);
            for (int f = 0; f < temperatura[i]; f++) {
                System.out.print("\u2584");
            }
            System.out.println(" " + temperatura[i] + "ºC");
        }
    }
}
