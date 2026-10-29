package clases;

public class Robot {

    private String identificador;
    private String nombre;
    private int bateria;

    /**
     *
     * @param id
     * @param nombre
     * @param bateria debe estar entre 0 y 100, si no, tendra el valor 100 por defecto
     */
    public Robot(String id, String nombre, int bateria){

        this.identificador = id ;
        this.nombre        = nombre;

        if ((bateria < 0) || (bateria > 100)) {
            this.bateria = 100 ;
        } else {this.bateria = bateria;}

    }

    public void recargar(){

        this.bateria += 20;
        if (this.bateria > 100) {
            this.bateria = 100;
        }

        System.out.printf("Bateria actual: %d%%\n",this.bateria);
    }

    @Override
    public String toString(){

        return String.format("Identificador: %s\nNombre: %s\nBateria (0-100): %d%%\n",this.identificador,this.nombre,this.bateria) ;
    }

    /**
     * Mostrar el nombre del robot y el tanto por ciento de la bateria
     * [**********]
     */
    public void estadoBateria(){

        int contador1 = 0;
        String estado = "";

        while(this.bateria/10 > contador1){
            contador1++;
            estado = estado + "#";
        }

        if (estado.length() <3) {
            estado = "\033[31m" + estado + "\033[0m" ;
        } else if (estado.length() < 6) {
            estado = "\033[32m" + estado + "\033[0m" ;
        } else if (estado.length() < 10) {
            estado = "\033[33m" + estado + "\033[0m" ;
        }

        while(estado.length()- < 0){
            estado = estado + "-";
        }

        System.out.printf("%s [%s] %d%%\033[0m\n",this.nombre,estado, this.bateria);
    }

    public void limpiar(int zonas){

        int contador = 0;

        if (zonas >0) {
            while (bateria >= 15 && zonas > 0) {

                bateria -= 15;
                zonas--;
                contador++;
            }

            System.out.printf("%s ha limpiado %d zonas\n", this.nombre, contador);
        } else {
            System.out.println("Introuduce un número real");
        }
    }
}