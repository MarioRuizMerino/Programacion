public class Ejercicio28 {

    public static final float DESCUENTO5 = 0.05f;
    public static final float DESCUENTO10 = 0.1f;
    public static final float DESCUENTO15 = 0.15f;
    public static final float IVA = 0.21f;
    public static final float IVAF = 0.16f;

    public static void main(String[] args) {

        String nombre;
        float precio;
        float unidades;
        Character fiesta;
        float iva = 0f;
        float piva;
        float descuento = 0f;
        float pdescuento;
        float totalsin;
        float total = 0f;

        System.out.printf("Introduce el nombre del artículo: ");
        nombre = System.console().readLine();
        System.out.printf("Introduce el precio del artículo: ");
        precio = Integer.parseInt(System.console().readLine());
        System.out.printf("Introduce el número de unidades vendidas: ");
        unidades = Integer.parseInt(System.console().readLine());
        System.out.printf("¿Aplicamos descuento en IVA por fiesta? (s/n): ");
        fiesta = System.console().readLine().charAt(0);



        if (unidades <=3){
            descuento = DESCUENTO5;
        } else if (unidades >3 && unidades <=10) {
            descuento = DESCUENTO10;
        } else if (unidades > 10) {
            descuento = DESCUENTO15;
        }

        pdescuento = -(precio * descuento);
        totalsin = precio*unidades + pdescuento*unidades;


        if (fiesta.equals('s')) {
            iva = IVAF;
        } else if (fiesta.equals('n')) {
            iva = IVA;
        }

        piva = iva * totalsin;

        total = totalsin + piva;


        System.out.printf("\n");

        System.out.println("Factura");
        System.out.println("========================================");
        System.out.printf("%-10s%30s\n", "Artículo", nombre);
        System.out.printf("%-10s%21.2f €/unidad\n", "Precio", precio);
        System.out.printf("%-10s%28.2f €\n", "Cantidad", unidades);
        System.out.printf("Descuento (%.0f%%)%24.2f €\n", descuento*100, pdescuento);
        System.out.printf("%10s %15.2f €\n", "Subtotal con descuento", totalsin);
        System.out.printf("IVA (%.0f%%)%+29.2f €\n", iva*100, piva);
        System.out.println("========================================");
        System.out.printf("\033[1;40m%-10s%28.2f €\033[0m\n","TOTAL", total);

    }

}
