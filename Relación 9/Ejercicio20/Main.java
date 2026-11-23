public class Main {
    public static void main(String[] args) {

        int[] vector = new int[20];
        int[] resultado;

        System.out.println("Array original:");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random()*101);
        }
        System.out.println(imprimir(vector));

        System.out.println("Array con los primos al principio:");
        resultado = ordenar(vector);
        System.out.println(imprimir(resultado));

    }

    private static String imprimir(int[] vector){
        String temp ;

        temp = "Índices: ";
        for (int i = 0; i < vector.length; i++) {
            temp = temp + i + " ";
        }

        temp = temp + "\nValores: ";
        for (int i = 0; i < vector.length; i++) {
            temp = temp + vector[i] + " ";
        }
        System.out.println();

        return temp;
    }

    private static boolean comprobacion(int numero){

        boolean noPrimo = true;
        int f = 2;

        while ((f < numero/2) && (noPrimo)){
            if (numero%f == 0){
                noPrimo = false;
            }
                f++;
        }

        return noPrimo;
    }

    private static int[] ordenar(int[] lista){
        int posicion = 0;
        int[] vector = new int[20];

        // colocamos en el nuevo array los números primos
        for (int numero: lista) {
            if (comprobacion(numero)){
                vector[posicion++] = numero;
            }
        }

        // OTRA MANERA DE HACER LOS FOR, FOREACH
        // colocamos en el nuevo array los números no primos
        for (int numero: lista) {
            if (!comprobacion(numero)){
                vector[posicion++] = numero;
            }
        }

        return vector;
    }
}