package clases;

public class Pocion {

    private String nombre;
    private int ingredientes;
    private int ingredientesPorDosis;
    private int dosisFabricadas;
    private int dosisFallidas;
    public Object getNombre;

//    CONSTRUCTOR -------------------------------------------------------------------------------------------------

    public Pocion(String nombre, int ingredientes, int ingredientesPorDosis) {

        this.nombre = nombre;
        this.ingredientes = ingredientes;
        this.ingredientesPorDosis = ingredientesPorDosis;
        this.dosisFabricadas = 0;
        this.dosisFallidas = 0;
    }


//    REPONER POCIONES -------------------------------------------------------------------------------------------------

    public boolean reponer(int cantidad){

        boolean reponer = false;

        if (cantidad>0){

            this.ingredientes += cantidad;
            reponer = true;

        }
        return reponer;
    }

//    FABRICAR POCIONES ------------------------------------------------------------------------------------------------

    public boolean fabricar(){

        boolean fabricar = false;

        if (this.ingredientes>this.ingredientesPorDosis){

            this.ingredientes -= this.ingredientesPorDosis;
            this.dosisFabricadas++;
            fabricar = true;

        } else{

            System.out.println("**ERROR: No hay ingredientes suficientes");
            dosisFallidas++;

        }
        return fabricar;
    }

//    FABRICAR LOTES DE POCIONES ---------------------------------------------------------------------------------------

    public int fabricar(int dosis){

        int fabricar = 0;

        if (dosis>0){

            while(this.ingredientes>this.ingredientesPorDosis && dosis>0) {

                this.ingredientes -= this.ingredientesPorDosis;
                this.dosisFabricadas++;
                fabricar++;
                dosis--;

            }

            if(this.ingredientes<this.ingredientesPorDosis){

                System.out.println("\n**ERROR: No hay ingredientes suficientes");
                dosisFallidas++;

            }
        }
        return fabricar;
    }

//    SETTER DE INGREDIENTES -------------------------------------------------------------------------------------------

    public void setingredientesPorDosis(int ingredientesPorDosis) {
        this.ingredientesPorDosis = ingredientesPorDosis;
    }

//    GETTER DE INGREDIENTES -------------------------------------------------------------------------------------------

    public int getIngredientes(){
        return this.ingredientes;
    }
//    GETTER DE INGREDIENTES POR DOSIS ---------------------------------------------------------------------------------

    public int getIngredientesPorDosis(){
        return this.ingredientesPorDosis;
    }

//    GETTER DE DOSIS FABRICADAS ---------------------------------------------------------------------------------------

    public int getDosisFabricadas(){
        return this.dosisFabricadas;
    }

//    GETTER DE DOSIS FALLIDAS -----------------------------------------------------------------------------------------

    public int getDosisFallidas(){
        return this.dosisFallidas;
    }

//    GETTER DE NOMBRE -------------------------------------------------------------------------------------------------

    public String getNombre(){
        return this.nombre;
    }

//    MOSTRAR ESTADISTICAS ---------------------------------------------------------------------------------------------

    public void mostrarEstadisticas(){

        for (int i = 10; i > 0; i--) {

            System.out.printf("%2d |",i);

            if (this.dosisFabricadas>=i){
                System.out.printf("%3s#%5s","","");
            } else{
                System.out.printf("%9s","");
            }


            if (this.dosisFallidas>=i){
                System.out.printf("#%5s","");
            } else{
                System.out.printf("%6s","");
            }


            if (this.ingredientes>=i){
                System.out.printf("#");
            }

            System.out.println("");
        }

        System.out.println("   +------------------");
        System.out.println("       F     X     I");
    }

//    TO STRING --------------------------------------------------------------------------------------------------------

    @Override
    public String toString() {
        return String.format("\n==============================\nPOCIÓN: %s\n==============================\n" +
                "%-25s%4d\n%-25s%4d\n%-25s%4d\n%-25s%4d\n", this.nombre.toUpperCase(), "Ingredientes disponibles:",
                this.ingredientes, "Ingredientes por dosis:", this.ingredientesPorDosis, "Dosis fabricadas:",
                this.dosisFabricadas, "Dosis fallidas:", this.dosisFallidas);
    }

}