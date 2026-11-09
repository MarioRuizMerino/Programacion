public class Ejercicio2{
    public static final float DESCUENTO = 15f;
    public static final float PENTRADA = 8.5f;
    public static final float PPALOMITA = 4.25f;
    public static final float PBEBIDA = 2.75f;
    public static void main(String[] args) {
        System.out.print("Cliente: ");
        String nombre = System.console().readLine();
        System.out.print("Número de entradas: ");
        float entrada = Float.parseFloat(System.console().readLine());
        System.out.print("Menús de palomitas: ");
        float palomita = Float.parseFloat(System.console().readLine());
        System.out.print("Bebidas: ");
        float bebida = Float.parseFloat(System.console().readLine());

        float descuentoEntrada = entrada*PENTRADA*DESCUENTO/100;
        float totalEntrada = entrada*PENTRADA;
        float totalPalomita = palomita*PPALOMITA;
        float totalBebida = bebida*PBEBIDA;

        System.out.println("======================================");
        System.out.println("         \uD83C\uDFAC  CINE ALAN TURING         ");
        System.out.println("======================================");
        System.out.printf("Cliente: %s\n\n", nombre);
        System.out.printf("%-20s%-10s%8s\n","Producto", "Cant.","Importe");
        System.out.println("--------------------------------------");
        System.out.printf("%-20s%5.0f%12.2f €\n","Entradas", entrada, totalEntrada);
        System.out.printf("%-20s%5.0f%12.2f €\n","Palomitas", palomita, totalPalomita);
        System.out.printf("%-20s%5.0f%12.2f €\n","Bebidas", bebida, totalBebida);
        System.out.println("--------------------------------------");
        System.out.printf("%-23s %12.2f €\n", "Subtotal: ",totalEntrada+totalPalomita+totalBebida);
        System.out.printf("%-23s %12.2f €\n", "Descuento entradas: ",descuentoEntrada);
        System.out.printf("\033[32;1m%-23s %12.2f €\033[0m\n", "TOTAL A PAGAR: ", ((totalEntrada-descuentoEntrada)+totalPalomita+totalBebida));
        System.out.println("======================================");

    }
}