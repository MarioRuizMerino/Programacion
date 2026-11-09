public class Main {
    public static void main(String[] args) {

        int num;
        int dig;
        float temp;
        int num1 = 0;
        String num2 = "";
        int i = 1;

        System.out.print("Introduce un número entero: ");
        num = Integer.parseInt(System.console().readLine());

        System.out.print("Introduce un dígito: ");
        dig = Integer.parseInt(System.console().readLine());

        temp = (float) (num);

        while ((int)(temp) > 0) {
            num1 = (int) ((num1*10) + ((temp%10)));
            temp = temp/10;

        }
        while ((int)(num1) > 0) {
            if((int) (num1%10)==dig){
                num2 = num2 + " " + i;
            }
            num1 = num1/10;
            i++;

        }
        System.out.printf("Contando de izquierda a derecha, el %d aparece dentro de %d en las siguientes posiciones: %s",dig, num, num2);
    }
}