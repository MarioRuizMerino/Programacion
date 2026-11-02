public class Main {
    public static void main(String[] args) {
        System.out.print("Introduce un número: ");
        int num = Integer.parseInt(System.console().readLine());
        System.out.println("  n  |   n2   |   n3   ");
        System.out.println("-----------------------");
        for (int i = 0; i < 5; i++) {
            System.out.printf(" %3d |  %4d  |  %4d\n", num, num * num, num * num * num);
            num++;
        }
    }
}
