public class Main {
    public static void main(String[] args) {

        int[] numeros = new int[12];
        int v1;
        int v2 = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random()*201);
        }
        System.out.println("Array original:");
        mostrar(numeros);

        System.out.print("Introduzca el número que quiere insertar: ");
        v1 = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca la posición donde lo quiere insertar (0 - 11): ");
        v2 = Integer.parseInt(System.console().readLine());


        for (int i = (numeros.length - 1); i > v2; i--) {
            numeros[i] = numeros[i - 1];
        }
        numeros[v2] = v1;

        mostrar(numeros);

    }

    private static void mostrar(int[] numeros){
            System.out.printf("%-7s","Valor");
        for (int i = 0; i < numeros.length ; i++) {
            System.out.printf("%5d", numeros[i]);
        }
        System.out.println();

            System.out.printf("%-7s","Índice");
        for (int i = 0; i < numeros.length ; i++) {
            System.out.printf("%5d", i);
        }
        System.out.println();
    }
}
