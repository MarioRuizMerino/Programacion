public class Gastos {

    // Crear un programa que calcule el costo del envio en funcion del total de la compra
    // 1. Tenemos una variable totalCompra
    // 2. Solicitamos al usuario el valor de la compra
    // 3. Si la compra es mayor o igual a 50€ => los gastos de envio son 0€
    // 4. Si la compra es menos de 50€ => los gastos de envio ascienden a 4.99€
    // 5. Mostrar por pantalla los gastos de envio en función del totalCompra

    public static void main(String[] args) {
        int totalCompra ;
    
        System.out.print("Introduce el valor de la compra: ");
        totalCompra = Integer.parseInt(System.console().readLine()) ;

        System.out.println((totalCompra >= 50)? "Los gastos de envio son 0€": "Los gastos de envio son 4.95€");
        
    }

    
}
