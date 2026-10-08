public class Ejercicio6 {
    public static void main(String[] args) {
        System.out.print("Introduzca la primera nota: ");
        float nota1 = Float.parseFloat(System.console().readLine());
        System.out.print("Ahora introduzca la segunda nota: ");
        float nota2 = Float.parseFloat(System.console().readLine());
        System.out.print("Por último introduzca la tercera nota: ");
        float nota3 = Float.parseFloat(System.console().readLine());

        System.out.printf("La media es de %.2f", (nota1+nota2+nota3)/3);
    }
}
