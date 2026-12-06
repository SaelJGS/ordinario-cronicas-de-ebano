package juego.objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private final double capacidadMaxima;
    private final List<Objeto> objetos = new ArrayList<>();

    public Inventario(double capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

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

    public List<Objeto> listar() {
        return Collections.unmodifiableList(objetos);
    }

    public List<Objeto> vaciar() {
        List<Objeto> sacados = new ArrayList<>(objetos);
        objetos.clear();
        return sacados;
    }
}
