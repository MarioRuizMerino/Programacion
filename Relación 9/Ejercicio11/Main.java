public class Main {
    public static void main(String[] args) {

        int[] lista = new int[100];
        int valor1 ;
        int valor2 ;

        for (int i = 0; i < lista.length; i++) {
            lista[i] = (int) (Math.random() *(20)+1);
        }
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i] + " ");
        }

        System.out.println("\n");
        System.out.print("Introduzca un número de los que se han mostrado: ");
        valor1 = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca el valor por el que quiere sustituirlo: ");
        valor2 = Integer.parseInt(System.console().readLine());
        System.out.println("");

        for (int i = 0; i < lista.length; i++) {
            if (lista[i] == valor1){
                System.out.print("\"" + valor2 + "\" ");
                lista[i] = valor2 ;
            }
            System.out.print(lista[i] + " ");
        }
    }
}
