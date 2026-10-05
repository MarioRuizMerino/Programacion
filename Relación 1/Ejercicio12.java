public class Ejercicio12 {
    public static void main(String[] args) {

        System.out.printf("\033[1;38;2;80;220;255mLABORATORIO DE FORMATOS\n\n");

        // Número entero

        System.out.printf("\033[1;38;2;80;220;255mNÚMERO ENTERO: 42\n\033[0m");
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%d\033[38;2;255;210;60m|\n\033[0m", "Decimal:", 42);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%8d\033[38;2;255;210;60m|\n\033[0m", "Alineado a la derecha:", 42);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%-8d\033[38;2;255;210;60m|\n\033[0m", "Alineado a la izquierda:", 42);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%08d\033[38;2;255;210;60m|\n\033[0m", "Con ceros a la derecha:", 42);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%+d\033[38;2;255;210;60m|\n\033[0m", "Con signo positivo:", 42);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%x\033[38;2;255;210;60m|\n\033[0m", "Hexadecimal:", 42);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%o\033[38;2;255;210;60m|\n\033[0m", "Octal:", 42);

        System.out.println();
        // Número decimal

        System.out.printf("\033[1;38;2;80;220;255mNÚMERO DECIMAL: 123.4567\n\033[0m");
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%.1f\033[38;2;255;210;60m|\n\033[0m", "Una cifra decimal:", 123.4567);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%.2f\033[38;2;255;210;60m|\n\033[0m", "Dos cifras decimales:", 123.4567);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%e\033[38;2;255;210;60m|\n\033[0m", "Notación científica:", 123.4567);
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%.4f\033[38;2;255;210;60m|\n\033[0m", "Cuatro cifras decimales:", 123.4567);

        System.out.println();
        // Texto

        System.out.printf("\033[1;38;2;80;220;255mTEXTO: Explorador\n\033[0m");
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%15s\033[38;2;255;210;60m|\n\033[0m", "Alineado a la derecha:", "Explorador");
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%-15s\033[38;2;255;210;60m|\n\033[0m", "Alineado a la izquierda:", "Explorador");
        System.out.printf("%-25s \033[38;2;255;210;60m|\033[0m%.5s\033[38;2;255;210;60m|\033[0m\n", "Cinco primeos caracteres:", "Explorador");
    }
}