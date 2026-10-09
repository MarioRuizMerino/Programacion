public class Ejercicio9 {
    public static void main(String[] args) {
        System.out.println("Este programa te dirá cuál es tu horóscopo.");
        System.out.print("Introduce el número del mes en que nació (1-12): ");
        int mes = Integer.parseInt(System.console().readLine());
        System.out.print("Ahora introduce el día: ");
        int dia = Integer.parseInt(System.console().readLine());

        if (mes < 1 || mes > 12) {
            System.out.println("El mes es no válido");
        }
        if (dia < 1 || dia > 31) {
            System.out.println("El día es no válido");
        }

        switch (mes) {
            case 1:
                if (dia >=1 && dia <=20) {
                    System.out.println("Su horóscopo es capricornio");
                }
                if (dia >20 && dia <=31){
                    System.out.println("Su horóscopo es acuario");
                }
                break;
            case 2:
                if (dia >=1 && dia <=18) {
                    System.out.println("Su horóscopo es acuario");
                }
                if (dia >18 && dia <=29){
                    System.out.println("Su horóscopo es piscis");
                }
                break;
            case 3:
                if (dia >=1 && dia <=20) {
                    System.out.println("Su horóscopo es piscis");
                }
                if (dia >20 && dia <=31){
                    System.out.println("Su horóscopo es aries");
                }
                break;
            case 4:
                if (dia >=1 && dia <=20) {
                    System.out.println("Su horóscopo es aries");
                }
                if (dia >20 && dia <=30){
                    System.out.println("Su horóscopo es tauro");
                }
                break;
            case 5:
                if (dia >=1 && dia <=21) {
                    System.out.println("Su horóscopo es tauro");
                }
                if (dia >21 && dia <=31){
                    System.out.println("Su horóscopo es géminis");
                }
                break;
            case 6:
                if (dia >=1 && dia <=22) {
                    System.out.println("Su horóscopo es géminis");
                }
                if (dia >22 && dia <=30){
                    System.out.println("Su horóscopo es cáncer");
                }
                break;
            case 7:
                if (dia >=1 && dia <=23) {
                    System.out.println("Su horóscopo es cáncer");
                }
                if (dia >23 && dia <=31){
                    System.out.println("Su horóscopo es leo");
                }
                break;
            case 8:
                if (dia >=1 && dia <=23) {
                    System.out.println("Su horóscopo es leo");
                }
                if (dia >23 && dia <=31){
                    System.out.println("Su horóscopo es virgo");
                }
                break;
            case 9:
                if (dia >=1 && dia <=23) {
                    System.out.println("Su horóscopo es virgo");
                }
                if (dia >23 && dia <=30){
                    System.out.println("Su horóscopo es libra");
                }
                break;
            case 10:
                if (dia >=1 && dia <=23) {
                    System.out.println("Su horóscopo es libra");
                }
                if (dia >23 && dia <=31){
                    System.out.println("Su horóscopo es escorpio");
                }
                break;
            case 11:
                if (dia >=1 && dia <=22) {
                    System.out.println("Su horóscopo es escorpio");
                }
                if (dia >22 && dia <=30){
                    System.out.println("Su horóscopo es sagitario");
                }
                break;
            case 12:
                if (dia >=1 && dia <=21){
                    System.out.println("Su horóscopo es sagitario");
                    }
                if (dia >21 && dia <=31){
                    System.out.println("Su horóscopo es capricornio");
                }
                break;
        }
    }
}
