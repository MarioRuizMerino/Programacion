public class Main {
    public static void main(String[] args) {

        System.out.println("Este programa calcula la media de los números positivos introducidos.");
        System.out.println("Para parar, introduzca un número negativo.");
        System.out.println("Vaya introduzca números: ");

        int num = 0;
        int suma = 0;
        int cont = -1;
        float media = 0;

        while (num >= 0){
            num = Integer.parseInt(System.console().readLine());
            suma += num;
            cont++;
        }

        media = (float) (suma / cont);

        System.out.printf("La media de los números positivos introducidos es %.2f", media);

    }
}
