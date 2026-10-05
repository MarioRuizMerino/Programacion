import java.util.Scanner;

public class Valor1a100 {
    public static void main(String[] args) {
        System.out.print("Introduce un valor de 1 a 100: ");
        Scanner sc = new Scanner(System.in) ;

        int numero = sc.nextInt();

        System.out.println((numero >= 1 && numero <=100)? "¡Enhorabuena! ¡El valor introducido está entre 1 y 100!": "¡Te he dicho que un valor entre 1 y 100!");    

        sc.close();
    }
}
