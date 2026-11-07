public class Main {
    public static void main(String[] args) {

        int num;
        float temp;
        int num1 = 0;

        System.out.print("Introduce un número entero: ");

        num = Integer.parseInt(System.console().readLine());

        temp = (float) (num);

        while ((int)(temp) > 0) {
            num1 = (int) ((num1*10) + ((temp%10)));
            temp = temp/10;

        }
        System.out.printf("Si le damos la vuelta al %d obtenemos el %d.",num, num1);
    }
}