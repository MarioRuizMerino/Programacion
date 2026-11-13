import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Arrays {

    private static final String[] DIAS_SEMANA = {"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"};

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {

        float[] semana ; // Defiendo una variable de tipo array qeu almacenamos valores

        semana = new float[7]; // Inicializo semana como un array de tamaño 7 de números float

        Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

        try{
            // Leemos temperaturas
            leerVector(semana, sc);

            // Mostramos temperaturas leídas: [ 12 | 20 | 32 ... ]
            mostrarVector(semana);

            // Mostramos la media, temperatura mínima y la máxima
            System.out.printf("La media es: %f", media(semana));

        } catch (InputMismatchException ime){
            System.out.println("**ERROR: los valores introducidos tienen que ser de tipo numérico");
        }

        sc.close();
    }

    public static float media(float[] vector){
        float media = 0;

        for (int i = 0; i < vector.length; i++) {
            media = media + vector[i];
        }
        return media;
    }

    /**
     * Leer vector.
     *
     * @param vector the vector
     * @param sc     the sc
     */
    public static void leerVector(float[] vector, Scanner sc){
        for (int i = 0; i < vector.length; i++) {
            System.out.printf("Introduce temperatura del %s: ", DIAS_SEMANA[i]);
            vector[i] = sc.nextFloat();
        }
    }

    /**
     * Mostrar vector.
     *
     * @param vector the vector
     */
    public static void mostrarVector(float[] vector){

        System.out.print("[");

        for (int i = 0; i < vector.length; i++) {
            System.out.printf(" %f ", vector[i]);
            if (i < vector.length - 1){
                System.out.print("|");
            }
        }

        System.out.print("]");

    }
}