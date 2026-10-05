public class Colores {
    
    public static void main(String[] args) {

        // Colores de letra
        System.out.println("\033[30mGris\033[0m");
        System.out.println("\033[31mRojo\033[0m");
        System.out.println("\033[32mVerde\033[0m");
        System.out.println("\033[33mAmarillo\033[0m");
        System.out.println("\033[34mAzul\033[0m");
        System.out.println("\033[35mMagenta\033[0m");
        System.out.println("\033[36mCyan\033[0m");
        System.out.println("\033[37mBlanco\033[0m\n");

        //System.out.println("");


        // Colores de fondo
        System.out.println("\033[40mNegro\033[0m");
        System.out.println("\033[41mRojo\033[0m");
        System.out.println("\033[42mVerde\033[0m");
        System.out.println("\033[43mAmarillo\033[0m");
        System.out.println("\033[44mAzul\033[0m");
        System.out.println("\033[45mMagenta\033[0m");
        System.out.println("\033[46mCyan\033[0m");
        System.out.println("\033[47mBlanco\033[0m\n");

        //System.out.println("");

        // Colores RGB personalizados (tinta)
        System.out.println("\033[38;2;123;86;219mMalva\033[0m");

        // Colores RGB personalizados (fondo)
        System.out.println("\033[48;2;237;255;90mAmarillo pollo\033[0m\n");
        
        //System.out.println("");

        // Estilos
        System.out.println("\033[1m- Negrita \033[0m");
        System.out.println("\033[3m- Itálica \033[0m");
        System.out.println("\033[4m- Subrayado \033[0m");

        // Combinando colores y estilos
        System.out.println("\033[1m\033[48;2;237;255;90m\033[38;2;123;86;219mAmarillo pollo\033[0m");

        // Caracateres UNICODE
        System.out.println("¡Hola mundo! \u263A");
        System.out.println("Ranita: \uD83D\uDC38");
        System.out.println("Robot: \uD83E\uDD16");
        System.out.println("Fantasma: \uD83D\uDC7B");

        // Impresión con formato
        int a = 21;
        int b = 13;
        int resultado = a * b;
        float c = 14.4f;
        String cadena = "Sayonara, baby";

        System.out.printf("El resultado de multiplicar " + a + " y " + b + " es " + resultado + "\n");
        System.out.printf("El resultado de multiplicar %d y %d es %d\n",a,b,resultado) ;
        
        System.out.printf("El número %8.2f tiene decimales\n", c) ;

        //Tipo especial STRING (cadena)
        System.out.printf("La cadena \'%s\' tiene exactamente %d caracteres\n", cadena , cadena.length());

    }

}
