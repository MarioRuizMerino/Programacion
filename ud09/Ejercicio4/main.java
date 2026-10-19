package clases.Personaje;

public class main {

    public static void main(String[] args) {
        clases.Personaje nathanDrake = new clases.Personaje("Nathan Drake",20);
        clases.Personaje kratos = new clases.Personaje("Kratos",70);

        // Mostramos estado inicial
        nathanDrake.mostrarEstado();
        kratos.mostrarEstado();

        // Atacamos a Kratos y mostramos estado
        nathanDrake.atacar(kratos);
        kratos.mostrarEstado();

        // Atacamos a Nathan Drake
        kratos.atacar(nathanDrake);

        // Curamos el primer personaje
        nathanDrake.curar(50);

        // Mostramos estado final de ambos
        nathanDrake.mostrarEstado();
        kratos.mostrarEstado();

    }
}
