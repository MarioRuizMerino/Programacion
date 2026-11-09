/**
 * Laboratorio de ALCHEMIA
 * Mario Ruiz Merino
 */
import clases.Pocion;
import clases.Pocion_Inestable;

public class Main {

    public static void main(String[] args) {

//        Variables
        
        int opcion;
        int num;

        Pocion curacion = new Pocion("Curación", 30, 4);
        Pocion_Inestable elixir = new Pocion_Inestable("Elixir caótico", 40);

//        Bucle
        
        do {
            menu();
            System.out.print("Selecciona una opcion: ");
            opcion = Integer.parseInt(System.console().readLine());

            switch (opcion) {
                
//                Switch de opciones
                
                case 1:
//                    Mostrar pociones
                    
                    mostrarPociones();
                    opcion = Integer.parseInt(System.console().readLine());
                    
                    if (opcion == 1) {
                        
                        System.out.println(curacion);
                        
                    } else if (opcion == 2) {
                        
                        System.out.println(elixir);
                        
                    }
                    break;
                    
                case 2:
                    
//                    Fabricar una dosis
                    
                    System.out.println("=== FABRICAR UNA DOSIS ===");
                    mostrarPociones();
                    opcion = Integer.parseInt(System.console().readLine());
                    
                    if (opcion == 1) {
                        
                        if (curacion.fabricar() == true){
                            
                            System.out.print("\nDosis fabricada correctamente.\nIngredientes restantes: ");
                            System.out.println(curacion.getIngredientes());
                            
                        }
                        
                    }else if (opcion == 2) {
                        
                        if (elixir.fabricar() == true){

                            System.out.print("\nDosis fabricada correctamente.\nIngredientes restantes: ");
                            System.out.println(elixir.getIngredientes());

                        }
                    }
                    break;
                    
                case 3:
                    
//                    Fabricar un lote

                    System.out.println("=== FABRICAR UN LOTE ===");
                    mostrarPociones();
                    opcion = Integer.parseInt(System.console().readLine());

                    System.out.print("Número de dosis: ");
                    num = Integer.parseInt(System.console().readLine());

                    if (opcion == 1) {
                        int temp = curacion.getDosisFabricadas();

                        if (curacion.fabricar(num) != 0){

                            System.out.printf("\nFabricación finalizada.\nDosis fabricadas: %d " +
                                    "\nIngredientes restantes: %d\n",(curacion.getDosisFabricadas()-temp) ,curacion.getIngredientes());

                        }

                    }else if (opcion == 2) {
                        
                        elixir.fabricar(num);
                        
                    }
                    break;
                    
                case 4:
                    
//                    Reponer ingredientes

                    System.out.println("=== REPONER INGREDIENTES ===");
                    mostrarPociones();
                    opcion = Integer.parseInt(System.console().readLine());
                    
                    System.out.print("Cantidad de ingredientes: ");
                    num = Integer.parseInt(System.console().readLine());
                    
                    if (opcion == 1) {
                        
                        if (curacion.reponer(num) == true){
                            
                            System.out.print("\nReposición realizada correctamente.\n");
                            System.out.printf("Ingredientes disponibles: %d\n", curacion.getIngredientes());
                            
                        } else {

                            System.out.println("**ERROR: Introduce una cantidad positiva de ingredientes.\n");
                            
                        }
                        
                    }else if (opcion == 2) {
                        
                        if (curacion.reponer(num) == true){

                            System.out.print("\nReposición realizada correctamente.\n");
                            System.out.printf("Ingredientes disponibles: %d\n", curacion.getIngredientes());

                        } else {

                            System.out.println("**ERROR: Introduce una cantidad positiva de ingredientes.\n");

                        }
                        
                    }
                    
                    break;
                    
                case 5:
                    
//                    Mostrar estadisticas
                    mostrarPociones();
                    opcion = Integer.parseInt(System.console().readLine());
                    System.out.println("");

                    if (opcion == 1) {
                        curacion.mostrarEstadisticas();
                    } else if (opcion == 2) {
                        elixir.mostrarEstadisticas();
                    }
                    
                    break;
                    
                case 0:
                    
//                    Salir
                    
                    break;
                    
                default:
                    
//                    Otros
                    
                    break;
                    
            }
        }while(opcion!=0);
 
    }

    /**
     * Muestra el menú de la aplicación en pantalla
     */
    public static void menu() {
        System.out.println("╔══════════════════════════════════╗") ;
        System.out.println("║       LABORATORIO ALCHEMIA       ║") ;
        System.out.println("╠══════════════════════════════════╣") ;
        System.out.println("║ 1. Mostrar pociones              ║") ;
        System.out.println("║ 2. Fabricar una dosis            ║") ;
        System.out.println("║ 3. Fabricar un lote              ║") ;
        System.out.println("║ 4. Reponer ingredientes          ║") ;
        System.out.println("║ 5. Mostrar estadísticas          ║") ;
        System.out.println("║ 0. Salir                         ║") ;
        System.out.println("╚══════════════════════════════════╝") ;
        System.out.println();
    }

    /**
     * Muestra las pociones disponibles en el laboratorio
     */
    public static void mostrarPociones() {
        System.out.println("\n1. Curación");
        System.out.println("2. Elixir caótico");
        System.out.println();
        System.out.print("Selecciona una opcion: ");
    }
}