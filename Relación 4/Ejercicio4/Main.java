public class Main {

    public static final int NUMERO = 2008;
    public static void main(String[] args) {
        int num = 0;
        int i = 0;
        while(i < 4 && num != NUMERO) {
            System.out.print("Introduce la clave de la caja fuerte: ");
            num = Integer.parseInt(System.console().readLine());
            i++;

        }
        if (num==NUMERO){
            System.out.println("La caja fuerte se ha abierto satisfactoriamente");
        } else {
            System.out.println("Lo siento, ha agotado las 4 oportunidades");
            System.out.println("Se ha emitido un aviso a la policia");
        }

    }
}
