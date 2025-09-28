
package ejercicios;

import entidades.Estudiante;

public class Ejercicio1Estudiante {
    public static void main(String[] args) {
        Estudiante est = new Estudiante("Juan", "Pérez", "Matemáticas", 8.5);
        est.mostrarInfo();
        est.subirCalificacion(1.0);
        est.mostrarInfo();
        est.bajarCalificacion(0.7);
        est.mostrarInfo();
    }
}

