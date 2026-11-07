public class Main {
    public static void main(String[] args) {

        float num;
        float total = 0;
        float i = 0;

        System.out.println("Por favor vaya introduciendo números.");
        System.out.println("El programa termina cuando la suma sea mayor que 10000.");

        while (total<10001){
            num = Integer.parseInt(System.console().readLine());
            i++;
            total += num;
        }

        System.out.printf("Ha introducido un total de %.0f números.\n", i);
        System.out.printf("La suma total es %.0f.\n", total);
        System.out.printf("La media es %.2f.", (total/i));

    }
}
