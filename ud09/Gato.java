public class Gato {

    // atributos / propiedad
    String nombre;
    String raza;
    String color;
    String sexo;

    int edad;
    float peso;

    // constructor de la clase
    // es un metodo especial que inizializa el estao del obejto
    // debe llamarse igual que la clase
    void Gato(String nombre, int edad, float peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    // métodos (acciones que realiza)
    void maulla() {
        System.out.println("Miauuuuuuu!");
    }

    void ronronea() {
        System.out.println("Brrrrrrrrr!");
    }

    void come() {
        System.out.println("Ñam!!");
    }

}