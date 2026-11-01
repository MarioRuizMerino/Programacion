package clases;

public class Pizza {

    private final String tamanio;
    private final String tipo;
    private String estado;

    public Pizza(String tamanio, String tipo) {
        this.tamanio = tamanio;
        this.tipo = tipo;
        this.estado = "pedida";
    }

    public void servir(){
        if(estado.equals("pedida")) {
            this.estado = "servida";
        } else  if(estado.equals("servida")) {
            System.out.printf("La pizza %s ya ha sido servida", this.tipo);
        }
    }

    @Override
    public String toString() {
        return String.format("Pizza %s, %s, %s",  this.tipo, this.tamanio, this.estado);
    }
}
