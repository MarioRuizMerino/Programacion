public class Ejercicio10 {
    public static void main(String[] args) {
        System.out.print("Introduce la hora: ");
        int hora = Integer.parseInt(System.console().readLine());
        System.out.print("Introduce los minutos: ");
        int minuto = Integer.parseInt(System.console().readLine());

        int segundo = ((24-(hora+1))*3600)+((60-minuto)*60);

        System.out.printf("Desde las %02d:%02d hasta la media noche faltan %d segundos", hora, minuto, segundo);
    }
}
