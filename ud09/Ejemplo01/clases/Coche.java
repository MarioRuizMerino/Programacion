package Ejemplo01.clases;

public class Coche extends Vehiculo {

    private String modelo;

    /**
     * @param modelo
     * */
    public Coche(String modelo) {
        super();
        this.modelo = modelo;
    }

    /**
     * @param marca
     * @param modelo
     * */
    public Coche(String marca, String modelo) {
        super(marca);
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    @Override
    public boolean equals(Object obj) {

        // Hacemos un casting e indicamos que OBJ es realmente una instancia de Coche
        Coche coche = (Coche) obj;

        if (this.modelo.equals(coche.getModelo())) {
            return true;
        } else {
            return false;
        }

        // Más simple:
        // return this.modelo.equals( ((Coche) obj).modelo) ;

        // return (obj==this) ||
        //        (obj!=null) &&
        //        this.modelo.equals( ((Coche) obj).modelo);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return super.toString() + " " + this.modelo;
    }
}
