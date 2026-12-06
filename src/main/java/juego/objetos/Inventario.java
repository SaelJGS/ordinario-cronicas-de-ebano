package juego.objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Inventario con capacidad máxima de peso. La capacidad es un atributo de cada
 * inventario (no es {@code static}).
 * <p>
 * Relación con los objetos: <b>agregación</b>; los objetos sobreviven al inventario.
 */
public class Inventario {
    private final double capacidadMaxima;
    private final List<Objeto> objetos = new ArrayList<>();

    public Inventario(double capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    /**
     * Agrega un objeto si cabe.
     *
     * @param objeto objeto a agregar
     * @throws IllegalArgumentException si se excede la capacidad o el objeto ya está
     */
    public void agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        if (objetos.contains(objeto)) {
            throw new IllegalArgumentException(objeto.getNombre() + " ya está en el inventario");
        }
        if (getPesoActual() + objeto.getPeso() > capacidadMaxima) {
            throw new IllegalArgumentException(String.format(
                    "No cabe %s (%.1f kg): el inventario lleva %.1f de %.1f kg",
                    objeto.getNombre(), objeto.getPeso(), getPesoActual(), capacidadMaxima));
        }
        objetos.add(objeto);
    }

    public boolean quitar(Objeto objeto) {
        return objetos.remove(objeto);
    }

    public double getPesoActual() {
        double total = 0;
        for (Objeto objeto : objetos) {
            total += objeto.getPeso();
        }
        return total;
    }

    public double getCapacidadMaxima() {
        return capacidadMaxima;
    }

    /**
     * @return los objetos como lista de solo lectura
     */
    public List<Objeto> listar() {
        return Collections.unmodifiableList(objetos);
    }

    /**
     * Saca todos los objetos; se usa cuando el personaje muere.
     *
     * @return los objetos que había
     */
    public List<Objeto> vaciar() {
        List<Objeto> sacados = new ArrayList<>(objetos);
        objetos.clear();
        return sacados;
    }
}
