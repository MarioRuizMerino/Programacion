package clases;

public class Terminal {

    private String numero;
    private int segundosConversacion;

    public Terminal(String numero) {
        this.numero = numero;
        this.segundosConversacion = 0;
    }

    public void llamar(Terminal terminal, int duracion) {
        this.segundosConversacion += duracion;
        terminal.segundosConversacion += duracion;
    }

    public void setSegundosConversacion(int segundosConversacion) {
        this.segundosConversacion += segundosConversacion;
    }

    public String getNumero() {
        return numero;
    }

    public int getSegundosConversacion() {
        return segundosConversacion;
    }

    @Override
    public String toString() {
        return String.format("Nº %s - %ds de conversación", numero, segundosConversacion);
    }
}
