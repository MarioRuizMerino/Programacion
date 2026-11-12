package clases;

public class Pocion_Inestable extends Pocion{

    private int semilla;
    private int entropia;



    public Pocion_Inestable(String nombre, int ingredientes) {
        super(nombre,ingredientes,5);
        semilla = (ingredientes + 5 + (int) (Math.random() * 10) + 1) % 11 ;
        entropia = (3 * semilla + 7) % 11;
    }

//    ACTUALIZAR ENTROPIA ----------------------------------------------------------------------------------------------

    public void actualizarEntropia(){
        entropia = (3 * entropia + semilla + 7) % 11;
    }

//    FABRICAR ---------------------------------------------------------------------------------------------------------
    public boolean fabricar(){

        boolean devuelve = false;

        if(entropia < 3){
            System.out.println("**ERROR: Entropía inferior a 3");
        }
        else{
            super.fabricar();
            devuelve = true;
        }
        return devuelve ;
    }

//    FABRICAR LOTES DE POCIONES ---------------------------------------------------------------------------------------
    public int fabricar(int num){

        int fabricar = 0;


        if(entropia < 3){
            System.out.println("**ERROR: Entropía inferior a 3");
        }
        else{

            if (num>0){
            fabricar(num);
        }
    }
    return fabricar;
    }


//    TO STRING --------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return String.format("\n==============================\nPOCIÓN: %s\n==============================\n" +
                        "%-25s%4d\n%-25s%4d\n%-25s%4d\n%-25s%4d\n%-25s%4d\n%-25s%4d\n", this.getNombre().toUpperCase(), "Ingredientes disponibles:",
                this.getIngredientes(), "Ingredientes por dosis:", this.getIngredientesPorDosis(), "Dosis fabricadas:",
                this.getDosisFabricadas(), "Dosis fallidas:", this.getDosisFallidas(), "Semilla: ", this.semilla,
                "Entropía actual: ", this.entropia);
    }
}