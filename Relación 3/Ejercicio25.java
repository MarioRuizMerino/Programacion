public class Ejercicio25 {

    public static final float MANZANA = 18f;
    public static final float FRESA = 16f;
    public static final float NEGRO = 14f;
    public static final float BLANCO = 15f;
    public static final float PNATA = 2.5f;
    public static final float PNOMBRE = 2.75f;

    public static void main(String[] args) {

        String sabor;
        String nata;
        String nombre;
        float precio = 0f;
        float snnata = 0f;
        float snnombre = 0f;


        System.out.printf("Elija un sabor (manzana, fresa o chocolate): ");
        sabor = System.console().readLine();

        if (sabor.equalsIgnoreCase("chocolate")) {
            System.out.printf("¿Qué tipo de chocolate? (negro o blanco): ");
            sabor = System.console().readLine();
        }

        System.out.printf("¿Quiere nata? (si o no): ");
        nata = System.console().readLine();

        System.out.printf("¿Quiere ponerle un nobmre? (si o no): ");
        nombre = System.console().readLine();


        switch (sabor.toLowerCase()) {
            case "manzana" -> precio = MANZANA;
            case "fresa" -> precio = FRESA;
            case "negro" -> precio = NEGRO;
            case "blanco" -> precio = BLANCO;
        }
        if (nata.toLowerCase().equals("si")) {
            snnata = PNATA;
        }
        if (nombre.toLowerCase().equals("si")) {
            snnombre = PNOMBRE;
        }


        System.out.printf(sabor.equals("blanco") || sabor.equals("negro")? "Tarta de chocolate %s: %.2f €\n" : "Tarta de %s: %.2f €\n", sabor, precio);

        if (nata.equalsIgnoreCase("si")){
            System.out.printf("Con nata: %.2f €\n", PNATA);
        }
        if (nombre.equalsIgnoreCase("si")){
            System.out.printf("Con nombre: %.2f €\n", PNOMBRE);
        }
        System.out.printf("Total: %.2f €", precio + snnata + snnombre);
    }
}
