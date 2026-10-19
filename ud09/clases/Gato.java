package clases;

public class Gato extends Animal {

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
    void Gato(String nombre, int edad, float peso) {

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

    // SETTER: permiten modificar el estado del objeto
    public void setRaza(String raza)  {
        this.raza = raza;
    }

    // métodos (acciones que realiza)
    public void maulla() {
        System.out.println("Miauuuuuuu!");
    }

    public void ronronea() {
        System.out.println("Brrrrrrrrr!");
    }

    public void come() {
        System.out.println("Ñam!!");
    }

}