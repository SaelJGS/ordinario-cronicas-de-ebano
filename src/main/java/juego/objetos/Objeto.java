package juego.objetos;

import juego.modelo.Personaje;

/**
 * Objeto que un personaje puede cargar en su inventario.
 * Es abstracto porque cada tipo se usa distinto.
 */
public abstract class Objeto {
    private final String nombre;
    private final double peso;

    protected Objeto(String nombre, double peso) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del objeto no puede estar vacío");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que 0");
        }
        this.nombre = nombre;
        this.peso = peso;
    }

    /**
     * Efecto del objeto sobre quien lo usa. Cada subtipo lo implementa.
     *
     * @param personaje personaje que usa el objeto
     */
    public abstract void usar(Personaje personaje);

    public String getNombre() {
        return nombre;
    }

    public double getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return nombre + " (" + peso + " kg)";
    }
}
