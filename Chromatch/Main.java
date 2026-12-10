import clases.Tablero ;
import clases.Coordenada ;
import clases.Partida ;

import java.util.Scanner ;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in) ;
        Partida partida = iniciarPartida(sc) ;

        jugarPartida(partida) ;

    }

    private static Partida iniciarPartida(Scanner sc){

        String nombre ;
        int input ;
        Partida partida = null;

        try {

            System.out.print("Introduce tu nombre: ") ;
            nombre = System.console().readLine() ;
            System.out.print("Introduce el tamaño del tablero: ") ;
            input = sc.nextInt() ;
            System.out.println();
            partida = new Partida(nombre, input) ;

            partida.mostrar() ;
        } catch (Exception e) {
            System.out.println("**ERROR: Introduce un valor") ;
        }


        return partida;
    }


    private static void jugarPartida(Partida partida){

        String nombre ;
        String input ;
        Coordenada coord1 ;
        Coordenada coord2 ;
        String[] coord ;

        try {
            do {

                do {



                    System.out.println("Introduce dos coordenadas (ej. C2 C3) o Q para salir") ;
                    System.out.println("───────────────────────────────────────────────────────────────────────────────────") ;
                    System.out.print("Movimiento >") ;
                    input = System.console().readLine() ;
                    coord = input.split(" ") ;

                    if (input.equalsIgnoreCase("q")){
                        System.out.println("Partida finalizada. ¡Hasta pronto!") ;
                        System.exit(0) ;
                    }

                    if (coord.length !=2){
                        System.out.println("**Debes introducir dos coordenadas**") ;
                    }


                } while (coord.length !=2) ;


                coord1 = new Coordenada( coord[0] ) ;
                coord2 = new Coordenada( coord[1] ) ;

                if (coord1.getColumna() > partida.getDimension() || coord1.getColumna() < 0 ||
                        coord1.getFila() > partida.getDimension() || coord1.getFila() < 0 ||
                        coord2.getColumna() > partida.getDimension() || coord2.getColumna() < 0 ||
                        coord2.getFila() > partida.getDimension() || coord2.getFila() < 0){
                    System.out.println("**ERROR: Las coordenadas están fuera del tablero.") ;
                    System.exit(-1) ;
                }
            }while (true);
            } catch (Exception ex) {
                System.out.println("**ERROR: Introduce un valor") ;
            }

    }


    /*
    private static void leerMovimientoProfe(Scanner sc){

     String linea ;
     Coordenada origen ;
     Coordenada destino ;
     String[] coordenadas ;
     boolean acabar = false ;

     do {
         System.out.println("\nIntroduce dos coordenadas (ej. C2 C3) o Q para salir") ;
         linea = sc.nextLine ;
         acabar = linea.equalsIgnoreCase("Q") ;

         if (!acabar){

             // separar las coordenadas
             coordenadas = linea.split(" ") ;

             // creamos las coordendas
             origen = new Coordenada(coordenadas[0]) ;
             destino = new Coordenada(coordenadas[1]) ;

         }



     } while (!acabar);

    }*/
}
