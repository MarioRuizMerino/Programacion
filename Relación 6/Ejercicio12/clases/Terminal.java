package clases;

public class Terminal {

    String numero;
    int segundosConversacion;

    public Terminal(String numero) {
        this.numero = numero;
        this.segundosConversacion = 0;
    }

    public void llamar(Terminal terminal, int duracion) {
        this.segundosConversacion += duracion;
        terminal.segundosConversacion += duracion;
    }


    @Override
    public String toString() {
        return String.format("Nº %s - %ds de conversación", numero, segundosConversacion);
    }
}
