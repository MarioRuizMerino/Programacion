public class Main {
    public static void main(String[] args) {
        int[] numero = new int[20];
        int[] cuadrado = new int[20];
        int[] cubo = new int[20];

        System.out.println("A continuación se muestran en tres columnas, un número aleatorio entre 0 y 100" +
                ", su cuadrado y su cubo: \n");

        for (int i = 0; i < numero.length; i++) {
            numero[i] = (int) (Math.random() *100 +1);
        }
        for (int i = 0; i < cuadrado.length; i++) {
            cuadrado[i] = numero[i]*numero[i];
        }
        for (int i = 0; i < cubo.length; i++) {
            cubo[i] = numero[i]*numero[i]*numero[i];
        }

        System.out.println("   n   |   n2   |   n3");
        System.out.println("-------------------------");
        for (int i = 0; i < numero.length; i++) {
            System.out.printf("%7d|%7d|%7d\n", numero[i], cuadrado[i], cubo[i]);
        }
    }
}
