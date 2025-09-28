
package ejercicios;

import entidades.NaveEspacial;

public class Ejercicio5NaveEspacial {
    public static void main(String[] args) {
        NaveEspacial apolo = new NaveEspacial("Apolo", 50);
        apolo.mostrarEstado();

        System.out.println("Intentando avanzar 60 sin recargar:");
        apolo.avanzar(60);

        System.out.println("Recargando 40:");
        apolo.recargarCombustible(40);
        apolo.mostrarEstado();

        System.out.println("Avanzando 60:");
        apolo.avanzar(60);
        apolo.mostrarEstado();
    }
    
}
