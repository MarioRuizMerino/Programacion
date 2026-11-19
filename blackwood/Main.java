import clases.*;
import clases.Enemigos.*;

public class Main{
    public static void main(String[] args) {
        Investigador test = new Investigador("test");
        System.out.println(test);
        test.atacar();
        test.sumarPuntos(10);
        test.registrarCaptura();
        System.out.println(test);
        Enemigo test1 = new Enemigo("Test1", 10, 1);
        System.out.println(test1);
    }
}