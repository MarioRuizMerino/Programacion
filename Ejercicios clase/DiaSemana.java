public class DiaSemana {

    public static void main(String[] args) {
        System.out.print("Dime el día de la semana (1-7): ");
        int dia = Integer.parseInt(System.console().readLine());
        
        if (dia == 1) {
            System.out.println("Es Lunes");
        } else if (dia == 2) {
            System.out.println("Es Martes");
        } else if (dia == 3) {
            System.out.println("Es Miércoles");
        } else if (dia == 4) {
            System.out.println("Es Jueves");
        } else if (dia == 5) {
            System.out.println("Es Viernes");
        } else if (dia == 6) {
            System.out.println("Es Sábado");
        } else if (dia == 7) {
            System.out.println("Es Domingo");
        } else {
            System.out.println("Introduce un número entre 1 y 7");
        }

        // Otra manera de hacerlo:

        switch (dia) {
            case 1:
                System.out.println("Es Lunes");
                break;
            case 2:
                System.out.println("Es Martes");
                break;
            case 3:
                System.out.println("Es Miércoles");
                break;
            case 4:
                System.out.println("Es Jueves");
                break;
            case 5:
                System.out.println("Es Viernes");
                break;
            case 6:
                System.out.println("Es Sábado");
                break;
            case 7:
                System.out.println("Es Domingo");
                break;
            default:
                System.out.println("Introduce un número entre 1 y 7");
        }
        
        if ((dia >= 1) && (dia <=5)) {
            System.out.println("Dia entre semana");
        } else if ((dia == 6) && (dia == 7)) {
            System.out.println("Fin de semana");
        } else {
            System.out.println("Introduce un número entre 1 y 7");
        }

        switch (dia) {
            case 1,2,3,4,5:
                System.out.println("Dia entre semana");
                break;
            case 6,7:
                System.out.println("Fin de semana");
                break;
            default:
                System.out.println("Introduce un número entre 1 y 7");
        }        
    }
}