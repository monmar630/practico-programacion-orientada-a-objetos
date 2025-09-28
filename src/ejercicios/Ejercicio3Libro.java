
package ejercicios;

import entidades.Libro;

public class Ejercicio3Libro {
    public static void main(String[] args) {
        Libro libro = new Libro("Cien Años de Soledad", "G. G. Márquez", 1967);
        libro.mostrarInfo();
        System.out.println("Intentando setear año inválido (3000):");
        libro.setAnioPublicacion(3000);
        libro.mostrarInfo();
        System.out.println("Seteando año válido (1970):");
        libro.setAnioPublicacion(1970);
        libro.mostrarInfo();
    }
    
}
