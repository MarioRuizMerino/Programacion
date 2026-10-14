public class Ejercicio13 {
    public static void main(String[] args) {
        System.out.println("Este programa pinta una pirámide.");
        System.out.print("Introduzca el carácter de relleno: ");
        char car = System.console().readLine().charAt(0);

        System.out.println("Elija un tipo de pirámide:");
        System.out.println("1. Con el vértice hacia arriba");
        System.out.println("2. Con el vértice hacia abajo");
        System.out.println("3. Con el vértice hacia la izquierda");
        System.out.println("4. Con el vértice hacia la derecha");
        System.out.printf("?");
        int pira = Integer.parseInt(System.console().readLine());

        System.out.println("La pirámide es:");
        if (pira == 1) {
            System.out.printf("  %s\n",car);
            System.out.printf(" %s%s%s\n",car,car,car);
            System.out.printf("%s%s%s%s%s\n",car,car,car,car,car);
        } else if (pira == 2) {
            System.out.printf("%s%s%s%s%s\n",car,car,car,car,car);
            System.out.printf(" %s%s%s\n",car,car,car);
            System.out.printf("  %s\n",car);
        } else if (pira == 3) {
            System.out.printf("  %s\n",car);
            System.out.printf(" %s%s\n",car,car);
            System.out.printf("%s%s%s\n",car,car,car);
            System.out.printf(" %s%s\n",car,car);
            System.out.printf("  %s\n",car);
        } else if (pira == 4) {
            System.out.printf("%s\n",car);
            System.out.printf("%s%s\n",car,car);
            System.out.printf("%s%s%s\n",car,car,car);
            System.out.printf("%s%s\n",car,car);
            System.out.printf("%s\n",car);
        }
    }
}
