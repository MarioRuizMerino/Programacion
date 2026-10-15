public class Ejercicio24 {

    public static final int ENTRADA = 8;
    public static final int DOBLE = 11;
    public static final int ESPECTADOR = 5;
    public static final float SOCIO = .1f;

    public static void main(String[] args) {
        System.out.println("Venta de entradas CineTuring");
        System.out.print("Número de entradas: ");
        float cantidadEntradas = Float.parseFloat(System.console().readLine());
        System.out.print("Día de la semana: ");
        String dia = System.console().readLine();
        System.out.print("¿Tienes tarjeta de CineTuring? (s/n): ");
        Character tarjeta = System.console().readLine().charAt(0);

        if (tarjeta == 's') {
            
        }

        System.out.println("");
        System.out.println("Aquí tiene sus entradas. Gracias por su compra.");

        if (dia.equalsIgnoreCase("miercoles")) {
            System.out.printf("%33s%d","Entradas individuales", cantidadEntradas);
            System.out.printf("%33s%5.2f €","Precio por entrada individual",5f);
            System.out.printf("%33s%5.2f €","Total",cantidadEntradas*5);
        }

    }
}
