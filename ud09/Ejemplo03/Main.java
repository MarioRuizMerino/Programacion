import java.util.Scanner;
import clases.MaquinaTragaperras;

public class Main {

    public static void main(String[] args) {

        int saldo ;
        int opcion ;
        char eleccion = 'S';
        MaquinaTragaperras tragaperras ;
        Scanner sc = new Scanner(System.in) ;

        // inicializamos/instanciamos la máquina tragaperras
        tragaperras = new MaquinaTragaperras(0) ;

        do {
            System.out.println("===== TRAGAPERRAS ALAN TURING =====") ;
            System.out.println("1. Empezar a jugar") ;
            System.out.println("2. Meter saldo") ;
            System.out.println("3. Sacar saldo") ;
            System.out.println("0. Salir") ;
            System.out.print("\nOpción: ") ;

            opcion = sc.nextInt() ;

            switch(opcion) {

                case 0  : break ;

                // JUGAR ===================================================
                // Mientras haya saldo y el jugador quiera continuar...
                case 1  :

                    while ( tragaperras.tieneSaldoSuficiente() && (eleccion == 'S') ) {

                        tragaperras.jugar();
                        System.out.printf("Saldo: %d\n", tragaperras.getSaldo()) ;

                        System.out.printf("¿Quieres tirar de nuevo? (S|N): ") ;
                        eleccion = sc.next().toUpperCase().charAt(0) ;

                    }

                    break ;

                // METER SALDO =============================================
                // Incrementamos el saldo del jugador
                case 2  :
                    System.out.print("Introduce el saldo: ") ;
                    saldo = sc.nextInt() ;
                    tragaperras.incrementarSaldo(saldo) ;
                    break ;

                // RETIRAR SALDO ===========================================
                // Permitimos que el jugador retire el saldo que quiera
                case 3  : break ;
                default :
                    System.out.println("**ERROR: opción incorrecta.\n") ;
            }

        } while (opcion != 0)  ;

        sc.close() ;
    }
}