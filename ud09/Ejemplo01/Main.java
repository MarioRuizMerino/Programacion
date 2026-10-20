package Ejemplo01;

import Ejemplo01.clases.Coche;

public class Main {
    public static void main(String[] args) {
        Coche deportivo = new Coche("deportivo");
        Coche segundoCoche  = new Coche("Deportivo");
        Coche fordMustang = new Coche("Ford","Mustang");

        System.out.println(deportivo);
        System.out.println(segundoCoche);
        System.out.println(fordMustang);

        //
        System.out.println(deportivo.equals(segundoCoche));
    }
}
