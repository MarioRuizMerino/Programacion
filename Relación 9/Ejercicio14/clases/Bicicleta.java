package clases;

public class Bicicleta extends Vehiculo{

    public void hacerCaballito(){
        System.out.println("La bicicleta está haciendo un caballito");
    }

    @Override
    public void desplazarse(){
        System.out.println("La bicicleta avanza pedaleando");
    }

}
