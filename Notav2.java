public class Notav2 {

    public static void main(String[] args) {
        float nota;
        System.out.print("¿Cuánto has sacado en el último examen? ");
        nota = Float.parseFloat(System.console().readLine());
        System.out.println((nota <5)? "Has suspendido": "Has aprobado");
    }
}