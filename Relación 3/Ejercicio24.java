public class Ejercicio24 {

    public static final float ENTRADA = 8f;
    public static final float DOBLE = 11f;
    public static final float ESPECTADOR = 5f;
    public static final float SOCIO = .1f;

    public static void main(String[] args) {

        float cantidadEntradas;
        String dia;
        Character tarjeta;
        float total;
        float descuento;

        System.out.println("Venta de entradas CineTuring");
        System.out.print("Número de entradas: ");
        cantidadEntradas = Float.parseFloat(System.console().readLine());
        System.out.print("Día de la semana: ");
        dia = System.console().readLine();
        System.out.print("¿Tienes tarjeta de CineTuring? (s/n): ");
        tarjeta = System.console().readLine().toLowerCase().charAt(0);



        System.out.println("");
        System.out.println("Aquí tiene sus entradas. Gracias por su compra.");


        if (tarjeta == 's') {

            if (dia.equalsIgnoreCase("miercoles")) {

                total = cantidadEntradas * ESPECTADOR;
                descuento = total * SOCIO;

                System.out.printf("%-33s%5.2f\n","Entradas individuales", cantidadEntradas);
                System.out.printf("%-33s%5.2f €\n","Precio por entrada individual",ESPECTADOR);
                System.out.printf("%-33s%5.2f €\n","Total",total);
                System.out.printf("%-33s%5.2f €\n","Descuento",descuento);
                System.out.printf("%-33s%5.2f €\n","Total",total - descuento);
            } else if (dia.equalsIgnoreCase("jueves")) {

                total = ((Math.round(cantidadEntradas/2) * DOBLE)/2) + cantidadEntradas%2 * ENTRADA;
                descuento = total * SOCIO;

                System.out.printf("%-33s%5.2f\n","Entradas parejas", cantidadEntradas);
                System.out.printf("%-33s%5.2f €\n","Precio por entrada individual",DOBLE);
                System.out.printf("%-33s%5.2f €\n","Total",total);
                System.out.printf("%-33s%5.2f €\n","Descuento",descuento);
                System.out.printf("%-33s%5.2f €\n","Total",total - descuento);
            } else {

                total = cantidadEntradas * ENTRADA;
                descuento = total * SOCIO;

                System.out.printf("%-33s%5.2f\n","Entradas individuales", cantidadEntradas);
                System.out.printf("%-33s%5.2f €\n","Precio por entrada individual",ENTRADA);
                System.out.printf("%-33s%5.2f €\n","Total",total);
                System.out.printf("%-33s%5.2f €\n","Descuento",descuento);
                System.out.printf("%-33s%5.2f €\n","Total",total - descuento);
            }
        } else if (tarjeta == 'n') {
            if (dia.equalsIgnoreCase("miercoles")) {

                total = cantidadEntradas * ESPECTADOR;

                System.out.printf("%-33s%5.2f\n", "Entradas individuales", cantidadEntradas);
                System.out.printf("%-33s%5.2f €\n", "Precio por entrada individual", ESPECTADOR);
                System.out.printf("%-33s%5.2f €\n", "Total", total);
                System.out.printf("%-33s%5.2f €\n", "Descuento", 0f);
                System.out.printf("%-33s%5.2f €\n", "Total", total);
            } else if (dia.equalsIgnoreCase("jueves")) {

                total = ((Math.round(cantidadEntradas/2) * DOBLE)/2) + cantidadEntradas % 2 * DOBLE;

                System.out.printf("%-33s%5.2f\n", "Entradas dobles", cantidadEntradas);
                System.out.printf("%-33s%5.2f €\n", "Precio por entrada individual", DOBLE);
                System.out.printf("%-33s%5.2f €\n", "Total", total);
                System.out.printf("%-33s%5.2f €\n", "Descuento", 0f);
                System.out.printf("%-33s%5.2f €\n", "Total", total);
            } else {

                total = cantidadEntradas * ENTRADA;

                System.out.printf("%-33s%5.2f\n", "Entradas individuales", cantidadEntradas);
                System.out.printf("%-33s%5.2f €\n", "Precio por entrada individual", ENTRADA);
                System.out.printf("%-33s%5.2f €\n", "Total", total);
                System.out.printf("%-33s%5.2f €\n", "Descuento", 0f);
                System.out.printf("%-33s%5.2f €\n", "Total", total);
            }
        } else{
            System.out.println("s/n");
        }
    }
}
