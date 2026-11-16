// EJERCICIO 1
// Desarrolla un programa en Java que permita representar un teléfono móvil y realizar algunas operaciones básicas.

// Clase Telefono
// Crea una clase con los siguientes atributos privados:
//  - marca: marca del teléfono
//  - modelo: modelo del teléfono
//  - batería: porcentaje de batería disponible

// Implementa un constructor que reciba la marca y el modelo. La batería debe comenzar al 100%.

// Añade lo siguientes métodos públicos:

//  - mostrarInformacion(): muestra todos los datos del teléfono
//  - usar(): recibe una cantidad de minutos cómo parámetro (información) y reduce la batería en un 2% por cada minuto de uso. La
//  batería NUNCA puede ser negativa.
//  - cargar(): aumenta la batería en el porcentaje indicado como parámetro, sin superar el 100%.

// Clase Ejemplo02.Main
// 1. Crea dos teléfonos de diferentes marcas y modelos.
// 2. Muestra la información de ambos.
// 3. Utiliza el primer teléfono durante 15 minutos.
// 4. Utiliza el segundo teléfono durante 30 minutos.
// 5. Carga un 20% la batería del segundo teléfono.
// 6. Muestra nuevamente la información de ambos terminales.

package clases;

public class Telefono {

    private String marca;
    private String modelo;
    private int bateria;


    public Telefono(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = 100;
    }

    public void mostrarInformacion() {
        System.out.printf("Marca: %s\n",this.marca);
        System.out.printf("Modelo: %s\n",this.modelo);
        System.out.printf("Batería: %d%%\n",this.bateria);
    }
    public int usar(int minutos) {
        this.bateria = this.bateria - (minutos*2);
        if (this.bateria<0){
            this.bateria = 0;
            System.out.println("Se ha quedado sin bateria");
            }
        return bateria;
    }
    public int cargar(int porcentaje) {
        this.bateria = this.bateria + porcentaje;
        if (this.bateria>100){
            this.bateria = 100;
        }
        return bateria;
    }
}