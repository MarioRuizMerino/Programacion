package clases;

public class Ameba {

    private int peso;

    public Ameba() {
        this.peso = 3;
    }

    public void comer(int cantidad) {
        this.peso += --cantidad;
    }

    public void comer(Ameba ameba) {
        this.peso += --ameba.peso;
        ameba.peso = 0;
    }

    @Override
    public String toString() {
        return String.format("Soy una ameba y peso %d microgramos", peso);
    }
}
