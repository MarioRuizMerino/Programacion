public  class Ejercicio1 {
    public static void main(String[] args) {
        System.out.print("Nombre de la nave: ");
        String nave = System.console().readLine();
        System.out.print("Distancia del viaje (km): ");
        float distancia = Float.parseFloat(System.console().readLine());
        System.out.print("Consumo (L/100 km): ");
        float consumo = Float.parseFloat(System.console().readLine());
        System.out.print("Precio del combustible (€/L): ");
        float precio = Float.parseFloat(System.console().readLine());

        System.out.println("");

        System.out.printf("\uD83D\uDE80 \033[36;1mINFORME DE MISIÓN\033[0m\n");
        System.out.printf("-------------------------------------\n");
        System.out.printf("Nave: \033[33m%s \033[0m\n", nave);
        System.out.printf("\033[34mDistancia: %.2f km\033[0m\n", distancia);
        System.out.printf("\033[34mCombustible: %.2f L\033[0m\n", consumo*distancia/100);
        System.out.printf("\033[32mCoste por 1000 km: %.2f €\033[0m\n\n", precio*consumo*10);
        System.out.printf("\033[38;2;100;200;255;1mCOSTE TOTAL: %.2f €\033[0m\n\n", precio*consumo*distancia/100);


    }
}