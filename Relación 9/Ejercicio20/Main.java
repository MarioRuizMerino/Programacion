import  clases.Revista;
import  clases.Libro;
import  clases.Publicacion;

public class Main {
    public static void main(String[] args) {

        Libro l001 = new Libro("L001", "El principito", 1943, "Antoine de Saint-Exupéry");
        Libro l002 = new Libro("L002", "La isla del tesoro", 1883, "Robert Louis Stevenson");
        Libro l003 = new Libro("L003", "Viaje al centro de la Tierra", 1864, "Julio Verne");
        Libro l004 = new Libro("L001", "Vamos a morir todos", 2024, "Emily Austin");
        Revista r001 = new Revista("R001", "Ciencia Hoy", 2026, 15);
        Revista r002 = new Revista("R001", "Tecnología al Día", 2026, 8);

        System.out.println("PUBLICACIONES");
        System.out.println(l001);
        System.out.println(l002);
        System.out.println(l003);
        System.out.println(r001);
        System.out.println(r002);

        System.out.println("\nGESTION DE PRESTAMOS");
        l002.prestar();
        l002.prestar();

        l002.devolver();
        l003.prestar();

        System.out.println("\nESTADO FINAL DE LOS LIBROS");
        System.out.println(l001);
        System.out.println(l002);
        System.out.println(l003);

        System.out.printf("\n¿Está disponible El principito? %s\n", l001.getPrestado()? "si":"no");

        System.out.println("\nCOMPROBACIÓN DE PUBLICACIONES");
        System.out.printf("¿Tienen el mismo código y se consideran iguales? %s\n", l001.equals(l004) ? "si" : "no");
        System.out.printf("¿Tienen el mismo hash? %s\n", (l001.hashCode() == l004.hashCode()) ? "si" : "no");
    }
}
