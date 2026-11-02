public class Main {
    public static void main(String[] args) {

        int base = 0;
        int exponente = 0;
        int total = base;

        System.out.println("Cálculo de una potencia");
        System.out.print("Introduzca la base: ");
        base = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca el exponente: ");
        exponente = Integer.parseInt(System.console().readLine());

        total = 1;
        for(int i = 1; i <= exponente; i++){
            total = total*base;
        }

        System.out.printf("%d^%d = %d", base, exponente, total);
    }
}
