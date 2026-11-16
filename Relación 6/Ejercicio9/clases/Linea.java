package clases;

public class Linea {

    private Punto inicio;
    private Punto fin;

    public Linea(Punto punto1, Punto punto2){
        this.inicio = punto1;
        this.fin = punto2;
    }

    @Override
    public String toString() {
        return "Linea formada por los puntos " + inicio + " y " + fin + ".";
    }

}
