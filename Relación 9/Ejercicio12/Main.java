import jdk.swing.interop.SwingInterOpUtils;

public class Main {
    public static void main(String[] args) {
        int[] vector = new int[20];
        int respuesta;

        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() * 401);
            System.out.print(vector[i] + " ");
        }

        System.out.println("\n\n¿Qué números quiere resaltar?");
        System.out.print("(1 - los múltiplos de 5, 2 - los múltiplos de 7): ");
        try {
            respuesta = Integer.parseInt(System.console().readLine());
            System.out.println("\n");

            switch (respuesta) {
                case 1:
                    for (int i = 0; i < vector.length; i++) {
                        if (vector[i]%5 == 0){
                            System.out.printf("[%d] ", vector[i]);
                        } else{
                            System.out.print(vector[i] + " ");
                        }
                    }
                    break;

                case 2:
                    for (int i = 0; i < vector.length; i++) {
                        if (vector[i]%7 == 0){
                            System.out.printf("[%d] ", vector[i]);
                        } else{
                            System.out.print(vector[i] + " ");
                        }
                    }
                    break;

                default:
                    System.out.println("**ERROR: Introduce un número entre 1 y 2");
                    break;
            }
        } catch (NumberFormatException nfe){
            System.out.println("**ERROR: Introduce un número entre 1 y 2");
        }
    }
}
