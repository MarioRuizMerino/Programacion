public class Ejercicio20 {
    public static void main(String[] args) {
        System.out.printf("Introduzca un día de la semana (de lunes a viernes): ");
        String dia = System.console().readLine();
        System.out.println("A continuación introduzca la hora (hora y minutos)");
        System.out.print("Hora: ");
        int hora = Integer.parseInt(System.console().readLine());
        System.out.print("Minutos: ");
        int minuto = Integer.parseInt(System.console().readLine());

        int minViernes = 0;

        if (hora <15 || hora == 15 && minuto == 0) {
            if (dia.toLowerCase().equals("lunes")) {
                minViernes = 24 * 4 * 60;
            } else if (dia.toLowerCase().equals("martes")) {
                minViernes = 24 * 3 * 60;
            } else if (dia.toLowerCase().equals("miercoles")) {
                minViernes = 24 * 2 * 60;
            } else if (dia.toLowerCase().equals("jueves")) {
                minViernes = 24 * 60;
            }
        } else {
            if (dia.toLowerCase().equals("lunes")) {
                minViernes = 24 * 3 * 60;
            } else if (dia.toLowerCase().equals("martes")) {
                minViernes = 24 * 2 * 60;
            } else if (dia.toLowerCase().equals("miercoles")) {
                minViernes = 24 * 60;
            }
        }

        minViernes = minViernes + (60-minuto) + ((15-(++hora))*60);

        System.out.printf("Faltan %d minutos para llegar al fin de semana.", minViernes);
    }
}
