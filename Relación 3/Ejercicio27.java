public class Ejercicio27 {

    public static final float PALMERA = 1.4f;
    public static final float DONUT = 1f;
    public static final float ACEITE = 1.2f;
    public static final float TORTILLA = 1.6f;
    public static final float ZUMO = 1.5f;
    public static final float CAFE = 1.2f;

    public static void main(String[] args) {

        String comida;
        String bebida;
        float pbebida = 0f;
        float precio = 0f;


        System.out.printf("¿Qué ha tomado de comer (palmera, donut o pitufo): ");
        comida = System.console().readLine();

        if (comida.equalsIgnoreCase("pitufo")) {
            System.out.printf("¿Con qué ha tomdao el pitufo? (aceite o tortilla): ");
            comida = System.console().readLine();
        }

        System.out.printf("¿Qué ha tomado de beber? (zumo o café): ");
        bebida = System.console().readLine();


        switch (comida.toLowerCase()) {
            case "palmera" -> precio = PALMERA;
            case "donut" -> precio = DONUT;
            case "aceite" -> precio = ACEITE;
            case "tortilla" -> precio = TORTILLA;
        }

        switch (bebida.toLowerCase()) {
            case "cafe" -> pbebida = CAFE;
            case "zumo" -> pbebida = ZUMO;
        }


        System.out.printf(comida.equals("aceite") || comida.equals("tortilla")? "Pitufo con %s: %.2f €\n" : "%s: %.2f €\n", comida, precio);
        System.out.printf(bebida.equals("zumo")? "Zumo: %.2f €\n" : "Café: %.2f €\n", pbebida);

        System.out.printf("Total desayuno: %.2f €", precio + pbebida);
    }
}
