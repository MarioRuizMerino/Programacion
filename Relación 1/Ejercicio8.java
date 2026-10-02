public class Ejercicio8{

    //Definimos la constante IVA (UPPER_SNAKE_CASE)
    public static float IVA = 0.21f ;

    public static void main(String[] args) {

        float precioCuaderno = 5.50f ;
        float precioBoli = 2.40f ;
        float precioCarpeta = 3.25f ;

        int cantidadCuadernos = 2;
        int cantidadBolis = 3;
        int cantidadCarpetas = 1;

        // Total sin IVA
        float total = (precioCuaderno*cantidadCuadernos) + (precioBoli*cantidadBolis) + (precioCarpeta*cantidadCarpetas);

        // IVA
        float totalIva = total*IVA ;

        // Total
        float importeTotal = totalIva + total ;

        // Título 
        System.out.printf("\t       \033[1mPAPELERÍA JAVA \t\n\033[0m");

        // Cabecera
        System.out.printf("---------------------------------------------\n");
        System.out.printf("%-29s%-10s%-5s", "\033[1mArtículo","Unidades","Importe\033[0m\n");
        System.out.printf("---------------------------------------------\n");

        // Cuerpo de la tabla
        System.out.printf("Cuaderno \t            %d       %.2f \u20AC\n",cantidadCuadernos, precioCuaderno);
        System.out.printf("Bolígrafo \t            %d       %.2f \u20AC\n",cantidadBolis, precioBoli);
        System.out.printf("Carpeta \t            %d       %.2f \u20AC\n",cantidadCarpetas, precioCarpeta);
        System.out.printf("---------------------------------------------\n");

        //Pie de la tabla
        System.out.printf("\033[1mTOTAL \t\t\t\t    \033[0m%.2f \u20AC\n", importeTotal);
        System.out.printf("IVA incluido: %.0f%%\n\n", IVA*100);

        // Despedida
        System.out.printf("\t ¡Gracias por tu compra!");
        }
}