public class Ejercicio15 {
    public static void main(String[] args) {
        System.out.println("Cuenta del restaurante");
        System.out.println("----------------------");

        System.out.printf("Importe de la cuenta (€): ");
        float cuenta = Float.parseFloat(System.console().readLine());
        
        System.out.print("Propina (%): ");
        float porcentaje = Float.parseFloat(System.console().readLine());
        
        System.out.print("Número de peronas: ");
        float personas = Float.parseFloat(System.console().readLine());
        
        System.out.println("");
        float propina = cuenta*porcentaje/100;

        System.out.printf("Propina: %.2f €\n", propina);
        System.out.printf("Total: %.2f €\n", propina+cuenta);
        System.out.printf("Cada persona debe pagar: %.2f €\n", (propina+cuenta)/personas);
    }
}
