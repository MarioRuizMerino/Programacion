public class Main {
    public static void main(String[] args) {
        int num= 0;
        int i = -1;
        int par = -1;
        int impar = 0;
        int iimpar = 0;

        System.out.println("Por favor, vaya introduciendo nñumeros enteros.");
        System.out.println("Puede terminar mediante la introducción de un número negativo.");

        while(num>=0){
            num = Integer.parseInt(System.console().readLine());

            if(num%2 == 0){
                if (par<num){
                    par = num;
                }
            }else{
                impar = impar + num;
                iimpar++;
            }
            i++;
        }

        System.out.printf("Ha introducido %d números positivos.\n", i);
        System.out.printf("La media de los impares es %d.\n", impar/iimpar);
        System.out.printf("El máximo de los pares es %d.", par);
    }
}
