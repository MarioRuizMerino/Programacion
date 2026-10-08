public class MayorMenorJubilado {
    public static void main(String[] args){
        System.out.print("Introduce tu edad: ");
        int edad = Integer.parseInt(System.console().readLine());
        if (edad <18){
            System.out.println("Eres menor de edad");
        } else if ((edad >=18) && (edad <65)) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Estás jubilado");
        }
    }
}