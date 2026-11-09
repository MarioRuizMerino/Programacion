public class Main {
    public static void main(String[] args) {
        int altura;

        System.out.print("Introduce la altura de la L:");
        altura = Integer.parseInt(System.console().readLine());

        for (int i = 0; i < (altura-1); i++) {
            System.out.println("*");
        }
        for (int i = 0; i < ((int) (altura/2)+1); i++) {
            System.out.print("* ");
        }
    }
}
