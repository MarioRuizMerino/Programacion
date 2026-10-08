public class Ejercicio1 {
    public static void main(String[] args) {
        System.out.printf("Introduce un día de la semana y te diré qué asignatura toca a primera hora de ese día: ");
        String diaSemana = System.console().readLine();

        switch (diaSemana.toLowerCase()) {
            case "lunes":
                System.out.println("\033[1mSOSTENIBILIDAD APLICADO AL SISTEMA PRODUCTIVO\033[0m");
                break;
            case "martes":
                System.out.println("\033[1mITINERARIO PERSONAL PARA LA EMPLEABILIDAD\033[0m");
                break;
            case "miércoles":
                System.out.println("\033[1mBASES DE DATOS\033[0m");
                break;
            case "miercoles":
                System.out.println("\033[1mBASES DE DATOS\033[0m");
                break;
            case "jueves":
                System.out.println("\033[1mITINERARIO PERSONAL PARA LA EMPLEABILIDAD\033[0m");
                break;
            case "viernes":
                System.out.println("\033[1mPROGRAMACIÓN\033[0m");
                break;
            default:
                System.out.printf("El día introducido no es correcto");
        }
    }
}