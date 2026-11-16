package clases;

public class Producto {

    private String nombre;
    private float precio;
    private int stock;
    private String codigo;

    public Producto(String nombre, float precio, String codigo) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = 0;
        this.codigo = codigo;
    }

    public void mostrarInformacion(){
        System.out.printf("%s - Precio: %.2f € - Stock: %d\n", this.nombre, this.precio, this.stock);
    }

    public void reponer(int cantidad){
        if(cantidad > 0) {
            this.stock += cantidad;
        } else {
            System.out.println("No se puede reponer una cantidad negativa");
        }
    }

    public void vender(int cantidad) {
        if(cantidad > 0 && this.stock >= cantidad) {
            this.stock -= cantidad;
            System.out.printf("Venta de %d unidades de %s. Importe: %.2f €\n", cantidad, this.nombre, cantidad * this.precio);
        } else if (cantidad > 0) {
            System.out.printf("No se pueden vender %d unidades de %s: stock insuficiente\n", cantidad, this.nombre);
        } else {
            System.out.println("No se puede vender una cantidad negativa");
        }
    }

    public void cambiarPrecio(float precio){
        if(precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("No se puede cambiar un precio negativa");
        }
    }

    @Override
    public boolean equals(Object obj) {
        return this.codigo.equals( ((Producto) (obj)).codigo);
    }

    @Override
    public int hashCode() {
        return this.codigo.hashCode();
    }
}
