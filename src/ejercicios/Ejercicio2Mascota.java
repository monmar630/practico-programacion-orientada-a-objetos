
package ejercicios;

import entidades.Mascota;

public class Ejercicio2Mascota {
    public static void main(String[] args) {
        Mascota m = new Mascota("Copito", "Perro", 3);
        m.mostrarInfo();
        m.cumplirAnios();
        System.out.println("Después de cumplir años:");
        m.mostrarInfo();
    }
    
}
