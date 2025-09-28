package entidades;

import java.time.Year;

public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anio);
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }

    public void setAnioPublicacion(int anio) {
        int actual = Year.now().getValue();
        if (anio > 0 && anio <= actual) {
            this.anioPublicacion = anio;
        } else {
            System.out.println("Año inválido: " + anio);
        }
    }

    public void mostrarInfo() {
        System.out.printf("Libro: '%s' de %s (%d)%n", titulo, autor, anioPublicacion);
    }
}

