import clases.Vehiculo;
import clases.Bicicleta;
import clases.Coche;
public class Main {
    public  static void main(String[] args) {

        Bicicleta bicicleta = new Bicicleta();
        Coche coche = new Coche();

        bicicleta.recorrer(20);
        coche.recorrer(300);
        bicicleta.recorrer(26);

        System.out.println("\nKILÓMETROS RECORRIDOS");
        System.out.printf("Bicicleta: %d km\n", bicicleta.getKilometrosRecorridos());
        System.out.printf("Coche: %d km\n", coche.getKilometrosRecorridos());

        System.out.println("\nACCIONES DE LOS VEHÍCULOS");
        bicicleta.hacerCaballito();
        coche.quemarRueda();

        System.out.println("\nCOMPROBACIÓN DEL POLIMORFISMO");
        bicicleta.desplazarse();
        coche.desplazarse();
    }
}
