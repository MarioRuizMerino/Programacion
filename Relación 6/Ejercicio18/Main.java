import clases.Producto;
public class Main {
    public static void main(String[] args) {

        Producto teclado = new Producto("Teclado", 25.0f, "P001");
        Producto tecladoi = new Producto("Teclado inalámbrico", 35.0f, "P001");
        Producto raton = new Producto("Ratón", 15.0f, "P002");

        teclado.reponer(10);
        tecladoi.reponer(5);
        raton.reponer(20);

        System.out.println("COMPARACIÓN DE PRODUCTOS");
        System.out.printf("producto1 == producto2: %s\n", teclado==tecladoi);
        System.out.printf("producto1.equals(producto2): %s\n", teclado.equals(tecladoi)?"si":"no");
        System.out.printf("producto1.equals(producto2): %s\n", teclado.equals(raton)?"si":"no");

    }
}
