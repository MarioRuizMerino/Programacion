public class Estadisticas {

    public static double media(int[] valores) {
        int suma = 0;
        for (int i = 0; i < valores.length; i++) {
            suma += valores[i];
        }
        return (double) suma / valores.length;
    }

    public static void main(String[] args) {
        int[] notas = {6, 8, 7};
        System.out.println("Media: " + media(notas));
    }
}