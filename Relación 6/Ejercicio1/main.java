import clases.Telefono;

public class main {
    public static void main(String[] args) {
        Telefono pixel9a = new Telefono("Google", "9a");

        pixel9a.mostrarInformacion();
        pixel9a.usar(15);
        pixel9a.mostrarInformacion();

        Telefono iphone18pro = new Telefono("Apple", "Iphone18");

        iphone18pro.mostrarInformacion();
        iphone18pro.usar(30);
        iphone18pro.cargar(20);
        iphone18pro.mostrarInformacion();
    }
}
