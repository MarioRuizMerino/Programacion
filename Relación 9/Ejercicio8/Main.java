import clases.Pizza;

public class Main {
    public static void main(String[] args) {

        Pizza margarita = new Pizza("mediana", "margarita");
        Pizza funghi = new Pizza("familiar", "funghi");
        Pizza cuatroQuesos = new Pizza("mediana", "cuatro quesos");

        funghi.servir();
        System.out.println("\nPEDIDOS DE PIZZA");
        System.out.println(margarita);
        System.out.println(funghi);
        System.out.println(cuatroQuesos);

        System.out.println("\nINTENTO DE SERVIR NUEVAMENTE");
        funghi.servir();

    }
}
