public class Ejercicio22 {

    public static final float CASADO = .2f;
    public static final float SOLTERO = .25f;

    public static void main(String[] args) {
        System.out.println("1 - Programador junior");
        System.out.println("2 - Programador senior");
        System.out.println("3 - Jefe de proyecto");

        System.out.print("Introduzca el cargo del empleado (1-3): ");
        int cargo = Integer.parseInt(System.console().readLine());
        System.out.print("¿Cuántos días ha estado de viaje visitando clientes? ");
        int dietas = Integer.parseInt(System.console().readLine());
        System.out.print("Introduzca su estado civil (1 - Soltero, 2 - Casado) ");
        int estado = Integer.parseInt(System.console().readLine());

        float sueldo = 0f;
        float iva = 0f;

        if (cargo == 1) {
            sueldo = 950f;
        } else if (cargo == 2) {
            sueldo = 1200f;
        } else if (cargo == 3) {
            sueldo = 1600f;
        }

        if (estado == 1) {
            iva = SOLTERO;
        }  else if (estado == 2) {
            iva = CASADO;
        }

        float costeDietas = dietas * 30f;
        float sueldoTotal = sueldo+costeDietas;
        float irpf = sueldoTotal*iva;
        float sueldoNeto = sueldoTotal-sueldoTotal*iva;


        System.out.println("-----------------------------");
        System.out.printf("|%-19s %.2f|\n","Sueldo base",sueldo);
        System.out.printf("|Dietas (%d viajes)    %.2f|\n",dietas, costeDietas);
        System.out.println("-----------------------------");
        System.out.printf("|%-19s %.2f|\n","Sueldo bruto",sueldoTotal);
        System.out.printf("|Retención IRPF (%.0f%%)  %.2f|\n",iva*100, irpf);
        System.out.println("-----------------------------");
        System.out.printf("|%-19s %.2f|\n","Sueldo neto",sueldoNeto);
        System.out.println("-----------------------------");
    }
}
