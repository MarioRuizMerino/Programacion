public class Ejercicio3 {
    public static void main(String[] args) {
        System.out.print("Introduzca el número de horas trabajadas durante la semana : ");
        int horas = Integer.parseInt(System.console().readLine());

        if (horas <= 40) {
            System.out.printf("El sueldo semanal que le corresponde es de %d euros.", horas*12);
        } else {
            horas -= 40;
            System.out.printf("El sueldo semanal que le corresponde es de %d euros.", (12*40)+(horas*16));
        }
    }
}