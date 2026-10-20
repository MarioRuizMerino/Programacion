package clases;

public class Perro extends Animal {

    // atributos / propiedad
    private String nombre;
    private String raza;
    private String color;
    private String sexo;

    int edad;
    float peso;

    // constructor de la clase
    // es un metodo especial que inizializa el estao del obejto
    // debe llamarse igual que la clase
    void Perro(String nombre, int edad, float peso) {

        super(nombre, edad);

        this.peso = peso;

    }

    // GETTER
//    public String getNombre()  {
//        return this.nombre;
//    }
//
//    public int getEdad()  {
//        return this.edad;
//    }

    public void habla(){
        System.out.println("Guau!");
    }

    // SETTER: permiten modificar el estado del objeto
    public void setRaza(String raza)  {
        this.raza = raza;
    }

    // métodos (acciones que realiza)
    public void ladra() {
        System.out.println("Guauuu!");
    }

    public void come() {
        System.out.println("Ñam!!");
    }

}