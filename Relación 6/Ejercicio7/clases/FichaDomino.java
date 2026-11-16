package clases;

public class FichaDomino {

    private int ladoIzquierdo;
    private int ladoDerecho;

    public FichaDomino(int ladoIzquierdo, int ladoDerecho) {
        this.ladoIzquierdo = ladoIzquierdo;
        this.ladoDerecho = ladoDerecho;
    }

    public void voletar() {
        int temp = this.ladoIzquierdo;
        this.ladoIzquierdo = this.ladoDerecho;
        this.ladoDerecho = temp;
    }

    public boolean encaja(FichaDomino ficha){
        return this.ladoIzquierdo == ficha.ladoDerecho || this.ladoIzquierdo == ficha.ladoIzquierdo || this.ladoDerecho == ficha.ladoDerecho || this.ladoDerecho == ficha.ladoIzquierdo;
    }

    @Override
    public String toString() {
//        return "[" + this.ladoIzquierdo + "|" + this.ladoDerecho + "]";

        String ladoIzquierdo = " ";
        String ladoDerecho = " ";

        switch (this.ladoIzquierdo) {
            case 1 -> ladoIzquierdo = "1";
            case 2 -> ladoIzquierdo = "2";
            case 3 -> ladoIzquierdo = "3";
            case 4 -> ladoIzquierdo = "4";
            case 5 -> ladoIzquierdo = "5";
            case 6 -> ladoIzquierdo = "6";
        }

        switch (this.ladoDerecho) {
            case 1 -> ladoDerecho = "1";
            case 2 -> ladoDerecho = "2";
            case 3 -> ladoDerecho = "3";
            case 4 -> ladoDerecho = "4";
            case 5 -> ladoDerecho = "5";
            case 6 -> ladoDerecho = "6";
        }

        return String.format("[%s|%s]", ladoIzquierdo, ladoDerecho);
    }
}
