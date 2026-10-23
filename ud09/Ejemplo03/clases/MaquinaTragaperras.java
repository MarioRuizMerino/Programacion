package clases;

public class MaquinaTragaperras {

    private static final int MINIMO = 1 ;
    private static final int MAXIMO = 3 ;
    private static final int PREMIO_TRES = 20 ;
    private static final int PREMIO_DOS  = 5 ;

    private int saldo ;
    private int costeTirada ;   // en euros

    /**
     * @param saldo
     */
    public MaquinaTragaperras(int saldo) {
        this.saldo = saldo ;
        this.costeTirada = 1 ;
    }

    /**
     * @return
     */
    public int getSaldo() {
        return this.saldo ;
    }

    /**
     * @param cantidad
     */
    public void incrementarSaldo(int cantidad) {
        this.saldo += cantidad ;
    }

    /**
     * @return
     */
    public boolean tieneSaldoSuficiente() {
        return (this.saldo >= this.costeTirada) ;
    }

    /**
     * @return
     */
    private int generaValorAleatorio() {
        return (int) (Math.random() * (MAXIMO - MINIMO + 1)) + MINIMO ;
    }

    /**
     * Hace una tirada y muestra el resultado en pantalla
     */
    public void jugar() {

        int slot1 ;
        int slot2 ;
        int slot3 ;
        int premio = 0 ;

        if (this.tieneSaldoSuficiente()) {

            // restamos al saldo el coste de la tirada
            //this.saldo = this.saldo - this.costeTirada ;
            this.saldo -= this.costeTirada ;

            // generamos la tirada aleatoriamente
            slot1 = this.generaValorAleatorio() ;
            slot2 = this.generaValorAleatorio() ;
            slot3 = this.generaValorAleatorio() ;

            // resultado de la tirada
            System.out.printf("[ %d | %d | %d ]\n", slot1, slot2, slot3) ;

            // comprobamos si hay premio:
            // - si coinciden todos, el premio es de 20€
            // - si coinciden dos, el premio es de 5€
            // comprobamos si hay premio 3 iguales
            if (slot1 == slot2 && slot1 == slot3) {
                premio = PREMIO_TRES ;
            } else if (slot1 == slot2 || slot1 == slot3 || slot2 == slot3) {
                premio = PREMIO_DOS ;

            }

            this.saldo += premio ;

            // mostramos el premio obtenido
            System.out.printf("Has ganado %d €\n", premio ) ;
        }
    }
}