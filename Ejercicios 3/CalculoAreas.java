public class CalculoAreas {
    public static void main(String[] args) {
        System.out.println("--- Menú de cálculo de áreas ---");
        System.out.println(" 1. Cuadrado");
        System.out.println(" 2. Rectángulo");
        System.out.println(" 3. Triángulo\n");
        System.out.print("Elige una opción (1-3): ");
        int num = Integer.parseInt(System.console().readLine());
        

        if (num == 1) {
            System.out.print("Introuce el lado del triangulo: ");
            int l = Integer.parseInt(System.console().readLine());
            System.out.printf("El área del cuadrado es: %d", l*l);
        } else if (num == 2) {
            System.out.print("Introuce la base del rectángulo: ");
            int br = Integer.parseInt(System.console().readLine());
            System.out.print("Introuce la altura del rectángulo: ");
            int hr = Integer.parseInt(System.console().readLine());
            System.out.printf("El área del rectángulo es: %d", br*hr);
        } else if (num == 3) {
            System.out.print("Introuce la base del triangulo: ");
            int bt = Integer.parseInt(System.console().readLine());
            System.out.print("Introuce la altura del triangulo: ");
            int ht = Integer.parseInt(System.console().readLine());
            System.out.printf("El área del triángulo es: %d", bt*ht/2);
        } else {
            System.out.println("No puedo calcularte más áreas, solo las que están establecidas");
        }
    }
}
