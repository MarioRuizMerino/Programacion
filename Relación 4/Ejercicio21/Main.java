public class Main {
    public static void main(String[] args) {

        int altura;
        int fila = 1;
        int columna = 0;

        System.out.print("Introduce la altura de la pirámide: ");
        altura = Integer.parseInt(System.console().readLine());


        for(int i = 0; i < altura; i++) {
            for(int filae = altura-1-i; filae != 0 ;filae-- ){
                System.out.print(" ");
            }
            fila++;
            for (int f = 1; fila != f ; f++) {
                System.out.print(f);
            }
            for (int f = fila-2; f != 0 ; f--) {
                System.out.print(f);
            }
            System.out.println("");
        }

    }
}