public class Ejercicio7 {
    public static void main(String[] args) {
        System.out.print("Introduzca la primera nota: ");
        float nota1 = Float.parseFloat(System.console().readLine());
        System.out.print("Ahora introduzca la segunda nota: ");
        float nota2 = Float.parseFloat(System.console().readLine());
        System.out.print("Por último introduzca la tercera nota: ");
        float nota3 = Float.parseFloat(System.console().readLine());

        float notaFinal = (nota1 + nota2 + nota3)/3;
        System.out.printf("La media es de %.2f\n", notaFinal);

        if (notaFinal <5){
            System.out.println("Insuficiente");
        } else if (notaFinal <=5 && notaFinal <6) {
            System.out.println("Suficiente");
        } else if (notaFinal <=7 && notaFinal <8) {
            System.out.println("Notable");
        } else if (notaFinal <=9 && notaFinal <=10) {
            System.out.println("Sobresaliente");
        }
    }
}
