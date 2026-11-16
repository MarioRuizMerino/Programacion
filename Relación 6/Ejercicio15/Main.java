import clases.Movil;
import clases.Terminal;

public class Main {
    public static void main(String[] args) {

        Movil movil1 = new Movil("678 11 22 33", "Rata");
        Movil movil2 = new Movil("644 74 44 69", "Mono");
        Movil movil3 = new Movil("622 32 89 09", "Bisonte");
        Terminal movil12 = movil1;

        movil1.llamar(movil2, 320);
        movil1.llamar(movil3, 200);
        movil2.llamar(movil3, 550);

        System.out.println("\nESTADO DE LOS MÓVILES");
        System.out.println(movil1);
        System.out.println(movil2);
        System.out.println(movil3);

        System.out.println("\nCOMPROBACIÓN DEL POLIMORFISMO");
        System.out.println(movil12);
    }
}
