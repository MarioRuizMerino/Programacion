import clases.FichaDomino;
import com.sun.security.jgss.GSSUtil;

import java.sql.SQLOutput;

public class Main {

    public static void main(String[] args) {
        FichaDomino ficha1 = new FichaDomino(6, 1);
        FichaDomino ficha2 = new FichaDomino(0, 4);
        FichaDomino ficha3 = new FichaDomino(3, 3);
        FichaDomino ficha4 = new FichaDomino(0, 1);

        System.out.println("FICHAS INICIALES");
        System.out.printf("Ficha 1: %s\n",ficha1);
        System.out.printf("Ficha 2: %s\n",ficha2);
        System.out.printf("Ficha 3: %s\n",ficha3);
        System.out.printf("Ficha 4: %s\n",ficha4);


        System.out.println("\nVOLTEAMOS LA SEGUNDA FICHA");
        ficha2.voletar();
        System.out.printf("Ficha 2: %s\n",ficha2);

        System.out.println("\nCOMPROBACIÓN DE ENCAJES");
        System.out.printf("¿La ficha 1 encaja con la ficha 4? %s \n", ficha1.encaja(ficha4)? "si" : "no" );
        System.out.printf("¿La ficha 1 encaja con la ficha 3? %s \n", ficha1.encaja(ficha3)? "si" : "no" );
        System.out.printf("¿La ficha 1 encaja con la ficha 2? %s \n", ficha1.encaja(ficha2)? "si" : "no" );
    }
}
