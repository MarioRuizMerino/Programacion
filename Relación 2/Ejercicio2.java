public class Ejercicio2 {
    public static void main(String[] args) {
        System.out.print("Introduzca el número de horas trabajadas durante la semana : ");
        int horas = Integer.parseInt(System.console().readLine());
        
        System.out.printf("Su salario semanal es de %d euros.", horas*12);
    }
}
