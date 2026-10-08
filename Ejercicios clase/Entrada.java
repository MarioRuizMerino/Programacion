public class Entrada {

    public static void main(String[] args) {

        String nombre;
        int edad;
        float estatura;

        // Solicitamos el nombre del usuario
        System.out.print("Dime como te llamas: ");
        nombre = System.console().readLine() ; // Para leer lo que el usuario escribe

        System.out.printf("Hola, %s, ¡encantado de concerte! \n", nombre);

        // Solicitamos la edad del usuario
        System.out.print("Dime cuantos años tienes: ");
        edad = Integer.parseInt( System.console().readLine() ) ; // Para pasar de string a integer

        System.out.printf("Dentro de 10 años tendrás %d años \n", edad + 10);

        // Solicitamos la estatura del usuario
        System.out.print("¿Cuánto mides?");
        estatura = Float.parseFloat( System.console().readLine() );

        System.out.printf("Mides %.2f metros", estatura );

    }

}