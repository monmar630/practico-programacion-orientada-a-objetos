package entidades;

public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;

    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }

    public void ponerHuevo() { huevosPuestos++; }
    public void envejecer() { edad++; }

    public void mostrarEstado() {
        System.out.printf("Gallina %d - Edad: %d - Huevos puestos: %d%n",
                          idGallina, edad, huevosPuestos);
    }
}
