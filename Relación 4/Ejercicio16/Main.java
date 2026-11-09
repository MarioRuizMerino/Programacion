public class Main {
    public static void main(String[] args) {

        int altura;
        char relleno;
        int medio = 0;
        int caracteres = 1;
        int test = 0;
        int test1 = 0;

        System.out.print("Introduce la altura de la pirámide: ");
        altura = Integer.parseInt(System.console().readLine());

        System.out.print("Introduce el carácter de relleno: ");
        relleno = System.console().readLine().charAt(0);

        medio = altura -1;

        for(int i = 0; i < altura; i++) {

            for(int a=test; a<medio; a++){
                System.out.print(" ");
            }
            for(int a=test1; a<caracteres; a++){
                System.out.print(relleno);
            }
            test++;
            test1-=2;

            System.out.println("");
        }

    }
}
