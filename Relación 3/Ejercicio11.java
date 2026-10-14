public class Ejercicio11 {
    public static void main(String[] args) {

        int punto = 0;

        System.out.println("\033[1mCUESTIONARIO DE 1ºDAM\033[0m");

        System.out.println("1. ¿Cuál de los siguientes tipos de datos tiene más precisión?");
        System.out.println("\t a. int");
        System.out.println("\t b. float");
        System.out.println("\t c. double");
        System.out.print("=> ");

        String r1 = System.console().readLine();
        if (r1.equals("a")) {
            System.out.println("Incorrecto\n");
        } else if (r1.equals("b")) {
            System.out.println("Incorrecto\n");
        } else if (r1.equals("c")) {
            System.out.println("Correcto\n");
            ++punto;
        } else {
            System.out.println("No has escrito un valor válido\n");
        }


        System.out.println("2. ¿Cuál es el lenguaje que se utiliza para hacer consultas en las bases de datos?");
        System.out.println("\t a. XML");
        System.out.println("\t b. SELECT");
        System.out.println("\t c. SQL");
        System.out.print("=> ");

        String r2 = System.console().readLine();
        if (r2.equals("a")) {
            System.out.println("Incorrecto\n");
        } else if (r2.equals("b")) {
            System.out.println("Incorrecto\n");
        } else if (r2.equals("c")) {
            System.out.println("Correcto\n");
            ++punto;
        } else {
            System.out.println("No has escrito un valor válido\n");
        }


        System.out.println("3. Para insertar un hiperenlace en una página se utilza la etiqueta...");
        System.out.println("\t a. href");
        System.out.println("\t b. a");
        System.out.println("\t c. link");
        System.out.print("=> ");

        String r3 = System.console().readLine();
        if (r3.equals("a")) {
            System.out.println("Incorrecto\n");
        } else if (r3.equals("b")) {
            System.out.println("Correcto\n");
            ++punto;
        } else if (r3.equals("c")) {
            System.out.println("Incorrecto\n");
        } else {
            System.out.println("No has escrito un valor válido\n");
        }


        System.out.println("4. ¿En qué directorio se encuentran los archivos de configuración de Linux?");
        System.out.println("\t a. /etc");
        System.out.println("\t b. /config");
        System.out.println("\t c. /cfg");
        System.out.print("=> ");

        String r4 = System.console().readLine();
        if (r4.equals("a")) {
            System.out.println("Incorrecto\n");
        } else if (r4.equals("b")) {
            System.out.println("Correcto\n");
            ++punto;
        } else if (r4.equals("c")) {
            System.out.println("Incorrecto\n");
        } else {
            System.out.println("No has escrito un valor válido\n");
        }


        System.out.println("5. ¿Cuál de las siguientes memorias es volátil?");
        System.out.println("\t a. RAM");
        System.out.println("\t b. EPROM");
        System.out.println("\t c. ROM");
        System.out.print("=> ");

        String r5 = System.console().readLine();
        if (r5.equals("a")) {
            System.out.println("Correcto\n");
            ++punto;
        } else if (r5.equals("b")) {
            System.out.println("Incorrecto\n");
        } else if (r5.equals("c")) {
            System.out.println("Incorrecto\n");
        } else {
            System.out.println("No has escrito un valor válido\n");
        }

        System.out.printf("Ha obtenido \033[1m%d puntos.\033[0m", punto);
    }
}
