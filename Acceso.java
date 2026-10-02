public class Acceso {
    
    public static String CODIGO = "1234";
    
    public static void main(String[] args) {

        System.out.print("Introduce el código: ");
        String cadena = System.console().readLine();
        
        if (cadena.equals(CODIGO)){
            System.out.println("Acceso permitido");
        } else {
            System.out.println("Acceso NO PERMITIDO");
        }

        // Lo mismo que 
        System.out.println(cadena.equals(CODIGO)? "Acceso permitido": "Acceso NO PERMITIDO");
    }
}
