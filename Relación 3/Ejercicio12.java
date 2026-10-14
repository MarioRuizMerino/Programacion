public class Ejercicio12 {
    public static void main(String[] args) {
        System.out.printf("Introduce un número entero: ");
        int num = Integer.parseInt(System.console().readLine());

        if (num % 2 == 0){
            if(num % 5 == 0){
                System.out.printf("El número introducido es \033[1mpar \033[0my \033[1mes \033[0mdivisible entre 5");
            } else {
                System.out.printf("El número introducido es \033[1mpar \033[0my \033[1mno es \033[0mdivisible entre 5");
            }
        } else  {
            if(num % 5 == 0){
                System.out.printf("El número introducido es \033[1mimpar \033[0my \033[1mes \033[0mdivisible entre 5");
            }
            else {
                System.out.printf("El número introducido es \033[1mimpar \033[0my \033[1mno es \033[0mdivisible entre 5");
            }
        }

    }
}
