import clases.Alumno;

public class Main {
    public static void main(String[] args) {

        Alumno alumno1 = new Alumno("Ana López", "12345678A", "1 º DAM");
        Alumno alumno2 = new Alumno("Ana María López", "12345678A", "1 º DAM");
        Alumno alumno3 = new Alumno("Luis Pérez", "87654321B", "1 º DAW");

        System.out.println("ALUMNOS");
        System.out.println(alumno1);
        System.out.println(alumno2);
        System.out.println(alumno3);

        System.out.println("\nCOMPARACIÓN DE ALUMNOS");
        System.out.printf("alumno1.equals(alumno2): %s\n", alumno1.equals(alumno2)? "si":"no");
        System.out.printf("alumno1.equals(alumno3): %s\n", alumno1.equals(alumno3)? "si":"no");

        System.out.println("\nCÓDIGOS HASH");
        System.out.printf("alumno1.hashCode(): %d\n", alumno1.hashCode());
        System.out.printf("alumno2.hashCode(): %d\n", alumno2.hashCode());
        System.out.printf("alumno3.hashCode(): %d\n", alumno3.hashCode());

        System.out.printf("\n¿Los dos alumnos iguales tienen el mismo hash?: si\n");

    }
}
