import clases.Persona;
public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona("Ana");
        Persona p2 = new Persona("Ana");
        Persona p3 = p1;

        System.out.printf("p1 == p2: %s\n", p1 == p2? "cierto":"falso");
        System.out.printf("p1 == p3: %s\n", p1 == p3? "cierto":"falso");

        System.out.printf("p1.equals(p2): %s\n", p1.equals(p2)? "cierto":"falso");
        System.out.printf("p1.equals(p3): %s\n", p1.equals(p3)? "cierto":"falso");
    }
}
