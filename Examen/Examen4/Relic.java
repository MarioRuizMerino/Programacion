import clases.Partida ;


public class Relic {

    private static final String BORRAR = "\033[H\033[2J" ;

    public static void main(String[] args) {

        jugar() ;

    }

    private static void jugar(){

        int opcion = 0 ;
        Partida partida = new Partida(3) ;

        do {

            try {

                partida.mostrar() ;

                System.out.println("\n\nOpciones:") ;
                System.out.println("0. Abandonar partida") ;
                System.out.println("1. Rotar fila") ;
                System.out.println("2. Rotar Columna") ;
                System.out.println("3. Rotar Región") ;
                System.out.printf("\nIntroduce opción: ") ;
                opcion = Integer.parseInt(System.console().readLine()) ;

                switch (opcion) {

                    case 1:
                        rotarFila(partida) ;
                        break ;

                    case 2:
                        rotarColumna(partida) ;
                        break ;

                    case 3:
                        rotarRegion(partida) ;
                        break ;

                    case 0:
                        break ;

                    default:
                        System.out.println("**ERROR: Introduce un número del 0 al 3") ;
                        break ;
                }
            } catch (NumberFormatException nfe){
                System.out.println(BORRAR);
                System.out.println("**ERROR: Introduce un número entero" );
                opcion = 4;
            } catch (IllegalArgumentException iae){
                System.out.println(BORRAR);
                System.out.println(iae.getMessage()) ;
                opcion = 4;
            } catch (IndexOutOfBoundsException ioobe){
                System.out.println(BORRAR);
                System.out.println(ioobe.getMessage()) ;
                opcion = 4;
            }


        } while(opcion != 0) ;

    }

    private static void rotarFila(Partida partida){

        int opcion = 0 ;
        String dir ;

//        do {

            System.out.print("Elige una fila para rotar: ") ;
            opcion = Integer.parseInt(System.console().readLine()) ;
            System.out.print("Elige una dirección para rotar (I - D): ") ;
            dir = System.console().readLine() ;

            if (dir.toLowerCase().charAt(0) == 'i') {
                partida.rotarFila(opcion, 0) ;
            } else if (dir.toLowerCase().charAt(0) == 'd') {
                partida.rotarFila(opcion, 1) ;
            }
//        } while (dir.toLowerCase().charAt(0) == 'i' || dir.toLowerCase().charAt(0) == 'd') ;
    }

    private static void rotarColumna(Partida partida){

        int opcion = 0 ;
        String dir ;

//        do {

            System.out.print("Elige una columna para rotar: ") ;
            opcion = Integer.parseInt(System.console().readLine()) ;
            System.out.print("Elige una dirección para rotar (A - B): ") ;
            dir = System.console().readLine() ;

            if (dir.toLowerCase().charAt(0) == 'i') {
                partida.rotarColumna(opcion, 0) ;
            } else if (dir.toLowerCase().charAt(0) == 'd') {
                partida.rotarColumna(opcion, 1) ;
            }
//        } while (dir.toLowerCase().charAt(0) == 'i' || dir.toLowerCase().charAt(0) == 'd') ;
    }

    private static void rotarRegion(Partida partida){

        int fil = 0 ;
        int col = 0 ;


        System.out.print("Elige una fila para rotar: ") ;
        fil = Integer.parseInt(System.console().readLine()) ;
        System.out.print("Elige una columna para rotar: ") ;
        col = Integer.parseInt(System.console().readLine()) ;

        partida.rotarRegion(fil, col) ;

    }
}
