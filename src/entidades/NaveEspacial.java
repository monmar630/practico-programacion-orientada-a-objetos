package entidades;

public class NaveEspacial {
    private String nombre;
    private int combustible;
    private static final int LIMITE = 100;
    private static final int COSTO_DESPEGUE = 10;

    public NaveEspacial(String nombre, int combustible) {
        this.nombre = nombre;
        this.combustible = Math.min(combustible, LIMITE);
    }

    public void despegar() {
        if (combustible >= COSTO_DESPEGUE) {
            combustible -= COSTO_DESPEGUE;
            System.out.println(nombre + " ha despegado. -" + COSTO_DESPEGUE + " combustible.");
        } else {
            System.out.println("Combustible insuficiente para despegar.");
        }
    }

    public void avanzar(int distancia) {
        if (distancia < 0) {
            System.out.println("Distancia inválida.");
            return;
        }
        if (combustible >= distancia) {
            combustible -= distancia;
            System.out.println(nombre + " avanzó " + distancia + " unidades.");
        } else {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " unidades.");
        }
    }

    public void recargarCombustible(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida para recargar.");
            return;
        }
        if (combustible + cantidad > LIMITE) {
            combustible = LIMITE;
            System.out.println("Combustible al máximo (" + LIMITE + ").");
        } else {
            combustible += cantidad;
            System.out.println("Recargados " + cantidad + " unidades. Combustible actual: " + combustible);
        }
    }

    public void mostrarEstado() {
        System.out.printf("%s - Combustible: %d/%d%n", nombre, combustible, LIMITE);
    }
}
