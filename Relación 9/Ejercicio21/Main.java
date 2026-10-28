import clases.Robot;
import java.util.Scanner;

public class Main {

    private static final String BORRAR = "\033[H\033[2J";

    public static void main(String[] args) {

        int opcion ;

        Robot walle = new Robot("R001", "wall-e", 70) ;
        Robot eva = new Robot("R002", "EVA", 60) ;

        Scanner entrada = new Scanner(System.in);

        System.out.println(BORRAR);
        do {
            System.out.println("============= ESTACIÓN ORIÓN =============");
            System.out.println("1. Mostrar información de los robots");
            System.out.println("2. Limpiar zonas");
            System.out.println("3. Recargar baterias");
            System.out.println("4. Mostrar bateria");
            System.out.println("5. Comparar robots");
            System.out.println("6. Cambiar identificador");
            System.out.println("0. Salir");
            System.out.println("==========================================");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();

            switch (opcion) {
                case 0 : break ;

                // MOSTRAR INFORMACIÓN DE LOS ROBOTS
                case 1 :
                    System.out.println(walle);
                    System.out.println(eva);
                    break;

                case 2 :
                    System.out.println("============= ELIGE ROBOT =============");
                    System.out.println("1. walle");
                    System.out.println("2. eva");
                    System.out.println("==========================================");
                    System.out.print("Seleccione una opción: ");


                    opcion = entrada.nextInt();

                    System.out.print("Seleccione cuantas salas quiere limpiar: ");
                    walle.limpiar(entrada.nextInt());
                    break;

                //  MOSTRAR BATERIA
                case 4 :
                    System.out.println("ESTADO DE LAS BATERIAS");
                    walle.estadoBateria();
                    break;


                default:
                    System.out.println("**ERROR: opcion incorrecta.\n");


            }

        } while(opcion != 0) ;





        entrada.close();

    }
}