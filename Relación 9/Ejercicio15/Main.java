import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        int[] vector = new int[100];
        int seleccion;
        int max = 0;
        int maxv = 0;
        int min = 500;
        int minv = 0;

        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() * 501);
            System.out.printf("%d ", vector[i]);
        }
        System.out.print("\n\n¿Qué quiere destacar? (1 - mínimo, 2 - máximo): ");
        seleccion = Integer.parseInt(System.console().readLine());

        for (int i = 0; i < vector.length; i++) {
            if (vector[i] < min){
                min = vector[i];
                minv = i;
            } else if (vector[i] > max) {
                max = vector[i];
                maxv = i;
            }
        }

        System.out.println();

        try {

            switch (seleccion) {
                case 1:
                    for (int i = 0; i < vector.length; i++) {
                        if (minv == i){
                            System.out.printf("**%d** ",vector[i]);
                        } else {
                            System.out.printf("%d ",vector[i]);
                        }
                    }
                    break;
                case 2:
                    for (int i = 0; i < vector.length; i++) {
                        if (maxv == i){
                            System.out.printf("**%d** ",vector[i]);
                        } else {
                            System.out.printf("%d ",vector[i]);
                        }
                    }
                    break;
                default:
                    System.out.println("**ERROR: Introduzca el número 1 o 2");
                    break;
            }
        } catch (InputMismatchException ime) {
            System.out.println("**ERROR: Introduzca el número 1 o 2");
        }
    }
}
