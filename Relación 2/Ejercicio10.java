public class Ejercicio10 {
    
    public static float IVA = 0.21f;
    public static void main(String[] args) {
        
        System.out.print("Introduzca la base imponible (precio del artículo sin IVA): ");
        float precio = Float.parseFloat(System.console().readLine());

        System.out.printf("%-15s %5.2f €\n","Base imponible", precio);
        System.out.printf("%-15s %5.2f €\n","IVA (21%)", precio*IVA);
        System.out.printf("-----------------------\n");
        System.out.printf("%-15s %5.2f €\n","Total", precio+(precio*IVA));
    }
}
