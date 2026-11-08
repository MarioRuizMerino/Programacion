public class Main {
    public static void main(String[] args) {
        int num ;
        int v = 0;
        int total = 0;

        System.out.print("Introduzca un número entero positivo (relativamente grande): ");
        num = Integer.parseInt(System.console().readLine());

        System.out.print("Introduzca un número entero positivo (relativamente pequeño): ");
        v = Integer.parseInt(System.console().readLine());

        System.out.printf("Los números enteros positivos menores de %d que no son divisibles entre %d son los siguientes:\n", num, v);
        for (int i = 1; i < num; i++) {
            if (i%v != 0){
                System.out.print(i + " ");
            }
        }
    }
}
