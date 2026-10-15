public class Ejercicio14 {
    public static void main(String[] args) {

        int puntaje = 0;

        System.out.println("\033[1mTEST DE FIDELIDAD\033[0m");
        System.out.println("=================");
        System.out.println("Este programa te dirá si hay posibilidad de que tu pareja te esté siendo infiel.\n\n");


        System.out.println("1. Tu pareja parece estar más inquieta de lo normal sin ningún motivo aparente.\n");
        System.out.print("(v)erdadero o (f)also: ");
        String vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }


        System.out.println("2. Ha aumentado sus gastos de vestuario.\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }


        System.out.println("3. Ha perdido el interés que mostraba anteriormente por ti.\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }
        System.out.println("4. Ahora se afeita y se asea con más frecuencia (si es hombre) o ahora se arregla el pelo y se asea con más frecuencia (si es mujer).\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }
        System.out.println("5. No te deja que mires la agenda de su teléfono móvil.\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }
        System.out.println("6. A veces tiene llamadas que dice no querer contestar cuando estás tú delante.\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }
        System.out.println("7. Últimamente se preocupa más en cuidar la línea y/o estar bronceado/a");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }
        System.out.println("8. Muchos días viene tarde después de trabajar porque dice tener mucho más trabajo.\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }
        System.out.println("9. Has notado que últimamente se perfuma más.\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }
        System.out.println("10. Se confunde y te dice que ha estado en sitios donde no ha ido contigo.\n");
        System.out.print("(v)erdadero o (f)also: ");
        vof = System.console().readLine();
        System.out.println("");
        if (vof.equals("v")){
            puntaje = puntaje + 3;
        }

        if (puntaje <= 10) {
            System.out.println("¡Enhorabuena! Tu pareja parece ser totalmente fiel.");
        } else if (11 <= puntaje && puntaje <= 22) {
            System.out.println("Quizás exista el pelilgro de otra persona en su vida o en su mente, aunque seguramente sea algo sin importancia. No bajes la guardia");
        } else if (22 <= puntaje && puntaje <= 30) {
            System.out.println("Tu pareja tiene todos los ingredientes para estar viviendo un romance con otra persona. Te consejamos que indagues un poco más y averigües qué es lo que está pasando por su cabeza.");
        } else {
            System.out.println("No debería salir este mensaje");
        }
    }
}
