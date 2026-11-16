import clases.Animal;
import clases.Perro;
import clases.Gato;
import clases.Vaca;

public class Main {
    public static void main(String[] args) {

        Perro toby = new Perro("Toby");
        Gato misi = new Gato("Misi");
        Vaca lola = new Vaca("Lola");


        Animal blanquito = new Perro("blanquito");
        Animal michi = new Gato("Michi");
        Animal vaca1 = new Vaca("Vaca1");

        System.out.println("ANIMALES");
        System.out.println(toby.getNombre());
        toby.hacerSonido();

        System.out.println("");

        System.out.println(misi.getNombre());
        misi.hacerSonido();

        System.out.println("");

        System.out.println(lola.getNombre());
        lola.hacerSonido();


        System.out.println("");
        System.out.println("POLIMORFISMO");
        blanquito.hacerSonido();
        michi.hacerSonido();
        vaca1.hacerSonido();

    }
}
