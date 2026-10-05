public class Ejercicio13 {
    public static void main(String[] args) {
    
        System.out.println("Conversor de tiempo");
        System.out.println("-------------------");
        System.out.print("Introduzca una cantidad de segundos: ");
        float seg = Float.parseFloat(System.console().readLine());

        float horas = seg/3600f;
        horas = Math.round(horas);

        float minutos = ((seg-(3600f*horas))/60);
        minutos = Math.round(minutos);

        float segundos = (seg-((3600f*horas)+(60f*minutos)));

        // Gracias a https://es.stackoverflow.com/questions/535399/java-eliminar-decimales-de-un-flotat-a-partir-de-ciertos-digitos

        System.out.printf("%.0f segundos son %.0f horas, %.0f minutos y %.0f segundos", seg, horas, minutos, segundos);

    }
}
