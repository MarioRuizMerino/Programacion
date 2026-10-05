public class Ejercicio12 {
    public static void main(String[] args) {
        System.out.print("Introduce la nota del primer examen: ");
        float nota = Float.parseFloat(System.console().readLine());
        System.out.print("¿Qué nota quieres sacare en el trimestre? ");
        float trimestre = Float.parseFloat(System.console().readLine());

        float resultado = (((trimestre)-(nota*.4f))/.6f);

        System.out.printf("Para tener un %.0f en el trimestre neccesita sacar un %.1f en el segundo examen.", nota, resultado);
    }
}
