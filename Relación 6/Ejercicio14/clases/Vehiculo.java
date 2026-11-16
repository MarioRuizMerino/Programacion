package clases;

public class Vehiculo {

    private int kilometrosRecorridos;

    public Vehiculo() {
        this.kilometrosRecorridos = 0;
    }

    public void recorrer(int kilometros) {
        if (kilometros > 0) {
            this.kilometrosRecorridos += kilometros;
        }
    }

    public int getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    public void desplazarse(){
        System.out.println("El vehículo se está desplazando");
    }

}
