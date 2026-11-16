import clases.Terminal;

public class Main {
    public static void main(String[] args) {
        Terminal terminal1 = new Terminal("678 11 22 33");
        Terminal terminal2 = new Terminal("644 74 44 69");
        Terminal terminal3 = new Terminal("622 32 89 09");
        Terminal terminal4 = new Terminal("664 73 98 18");

        System.out.println("ESTADO INICIAL");
        System.out.println(terminal1);
        System.out.println(terminal2);

        terminal1.llamar(terminal2, 320);
        terminal1.llamar(terminal3, 200);

        System.out.println("\nESTADO FINAL");
        System.out.println(terminal1);
        System.out.println(terminal2);
        System.out.println(terminal3);
        System.out.println(terminal4);
    }
}
