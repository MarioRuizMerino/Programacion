public class Nota {
    public static void main (String[] args) {
        
        float nota;
        System.out.printf("Introuce tu nota: ");
        nota = Float.parseFloat(System.console().readLine());

        if (nota <5){
            System.out.println("Has suspendido");
        }
        if (5 <= nota && nota <7) {
            System.out.println("Has aprobado");
        }
        if (7 <= nota && nota <9) {
            System.out.println("Tienes un notable");
        }
        if (9 <= nota && nota <= 10) {
            System.out.println("Tienes un sobresaliente");
        }
    }
}
