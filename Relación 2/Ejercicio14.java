public class Ejercicio14 {
    public static void main(String[] args) {
        System.out.println("Coste del viaje");
        System.out.println("---------------");
        
        System.out.print("Distancia que va a recorrer (km): ");
        float km = Float.parseFloat(System.console().readLine());
        
        System.out.print("Consumo medio del vehículo (l/100km): ");
        float lx100 = Float.parseFloat(System.console().readLine());
        
        System.out.print("Precio del combustible (€/l): ");
        float precio = Float.parseFloat(System.console().readLine());

        System.out.println("");

        float combustible = ((lx100*km)/100f) ;

        System.out.printf("Combustible necesario: %.2f litos\n", combustible);
        System.out.printf("Coste del viaje: %.2f €\n", combustible*precio);
    }
}
