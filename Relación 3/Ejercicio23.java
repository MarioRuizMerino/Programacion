public class Ejercicio23 {

    public static final float PESCUDO = 2.5f;
    public static final float ENVIO = 3.25f;

    public static void main(String[] args) {
        System.out.print("Introduzca la altura de la bandera en cms: ");
        int altura = Integer.parseInt(System.console().readLine());
        System.out.print("Ahora introduzca la anchura: ");
        int anchura = Integer.parseInt(System.console().readLine());
        System.out.print("¿Quiere escudo bordado? (s/n) ");
        char escudo = System.console().readLine().charAt(0);
        System.out.print("Gracias, aquí tiene el desglose de su compra.\n");


        float bandera = altura*anchura;
        float precioBandera = bandera*0.01f;
        float costeEscudo = 0f;
        float total = precioBandera + costeEscudo+ ENVIO;

        System.out.printf("Bandera de %.0f cm\u00B2: \t %.2f €\n", bandera,precioBandera);
        if (escudo=='s'){
            System.out.printf("Escudo: \t\t %.2f €\n", PESCUDO);
            costeEscudo = PESCUDO;
        } else if (escudo == 'n') {
            System.out.printf("Sin escudo: \t\t 0,00 €\n");
        }

        System.out.printf("Gstos de envío: \t %.2f €\n",ENVIO);
        System.out.printf("\033[1mTotal:  \t\t %.2f €\033[0m\n",total );

    }
}
