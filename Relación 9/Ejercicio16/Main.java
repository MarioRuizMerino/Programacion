import clases.*;

public class Main {
    public static void main(String[] args) {

        Empleado ana = new Empleado("Ana", 1500f);
        Programador luis = new Programador("Luis", 1800f, 10f);
        Comercial marta = new Comercial("Marta", 1400f, 5000f);

        Empleado ana1 = ana;
        Empleado luis1 = luis;
        Empleado marta1 = marta;


        System.out.println("SALARIO DE LOS EMPLEADOS");
        System.out.printf("Ana: %.2f €\n",  ana.calcularSalario());
        System.out.printf("Luis: %.2f €\n",  luis.calcularSalario());
        System.out.printf("Marta: %.2f €\n",  marta.calcularSalario());

        System.out.println("\nCOMPROBACIÓN DEL POLIMORFISMO");
        System.out.printf("Ana: %.2f €\n",  ana1.calcularSalario());
        System.out.printf("Luis: %.2f €\n",  luis1.calcularSalario());
        System.out.printf("Marta: %.2f €\n",  marta1.calcularSalario());

    }
}
