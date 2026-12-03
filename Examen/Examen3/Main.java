import clases.Memoria;
import clases.Proceso;

import java.sql.SQLOutput;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        int bancos;
        int bloques;

        String opcion = " ";
        int proc = 1;
        Proceso temp = new Proceso(2);



        try {
            do {

                System.out.printf("Introduce el numero de bancos: ");
                bancos = Integer.parseInt(System.console().readLine());

                System.out.printf("Introduce el numero de bloques por banco: ");
                bloques = Integer.parseInt(System.console().readLine());

                Memoria memoria = new Memoria(bancos, bloques);

                memoria.avanzarCiclo();
                System.out.println("Pulsa INTRO para generar un proceso aleatorio y cargarlo en memoria.");
                System.out.println("Pulsa M si quieres introducir un proceso manualmente.");
                System.out.println("Pulsa S si quieres salir:");
                opcion = System.console().readLine();

                switch (opcion) {
                    case " ":
                        Proceso proceso = simulacion();
                }

            } while (opcion.equals("s") && opcion.equals("S"));


        } catch (NumberFormatException nfe){} {
            System.out.println("**ERROR: Introduce un número entero");
        }


    }
    private static Proceso simulacion(){
//        return new Proceso(Math);
        return null;
    }
}
