import clases.Producto;

public class Main {

    public static void main(String[] args) {

        Producto teclado = new Producto("Teclado", 25f);
        Producto raton = new Producto("Ratón", 15f);

        System.out.println("ESTADO INICIAL");
        teclado.mostrarInformacion();
        raton.mostrarInformacion();


        System.out.println("\nOPERACIONES");
        teclado.reponer(20);
        raton.reponer(10);

        teclado.vender(5);
        raton.vender(15);

        teclado.cambiarPrecio(30f);
        raton.cambiarPrecio(-20f);

        System.out.println("\nESTADO FINAL (PRECIO DEL TECLADO ACTUALIZADO A 30,00 €)");
        teclado.mostrarInformacion();
        raton.mostrarInformacion();

    }
}
