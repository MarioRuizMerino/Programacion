import java.util.Locale;
import java.util.Scanner;

public class Ejercicio3 {
    public static final float PRECIOHORA = 20f;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        sc.useLocale(Locale.ENGLISH);

        System.out.print("Nombre del robot: ");
        String nombre = sc.nextLine();

        System.out.print("Código de identificación: ");
        String codigo = sc.nextLine();

        System.out.print("Año de fabricación: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Autonomía (horas): ");
        float autonomia = sc.nextFloat();
        sc.nextLine();

        System.out.print("Consumo (kWh/h): ");
        float consumo = sc.nextFloat();
        sc.nextLine();

        System.out.print("¿Tiene inteligencia aritificial (sí/no)? ");
        String ia = sc.nextLine();

        float consumohora = consumo*PRECIOHORA/100f;
        float energia = consumo*8f ;

        System.out.println("======================================");
        System.out.println("          \uD83E\uDD16  \033[1mFICHA DEL ROBOT       \033[0m");
        System.out.println("======================================");
        System.out.printf("%-25s %12s\n", "Nombre:", nombre.toUpperCase());
        System.out.printf("%-25s %12s\n", "Código:", codigo.toUpperCase());
        System.out.printf("%-25s %7d años\n", "Antigüedad:", 2026-year);
        System.out.printf("%-25s %10.2f h\n", "Autonomía:", autonomia);
        System.out.printf("%-25s %12.2f\n", "Autonomía en minutos:", autonomia*60);
        System.out.printf("%-25s %8.2f kWh\n", "Consumo total:", autonomia*consumo);
        System.out.printf("%-25s %12s\n", "Inteligencia artificial:", ia);
        System.out.println("--------------------------------------");
        System.out.printf("\033[38;2;255;210;0;1m%-25s %10.2f €\033[0m\n", "Coste por hora: ",consumohora);
        System.out.printf("\033[38;2;120;0;170;1m\033[48;2;170;235;170m%-25s %10.2f €\033[0m\n", "COSTE ELÉCTRICO: ",consumohora*autonomia);
        System.out.printf("\033[38;2;0;200;255;3m%-25s %8.2f kWh\033[0m\n", "Energía del turno: ",energia);
        System.out.printf("\033[38;2;255;230;80;1m\033[48;2;25;55;140m%-25s %10.2f €\033[0m\n", "Coste del turno (8 h): ",energia*PRECIOHORA/100);
        System.out.println("======================================");

        sc.close();
    }
}
