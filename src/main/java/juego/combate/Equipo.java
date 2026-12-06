package juego.combate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import juego.modelo.Personaje;

/**
 * Equipo de hasta {@value #MAX_MIEMBROS} personajes.
 * <p>
 * Relación con Personaje: <b>agregación</b>; al disolverse, los personajes siguen existiendo.
 */
public class Equipo {
    public static final int MAX_MIEMBROS = 3;

    private final String nombre;
    private final List<Personaje> miembros = new ArrayList<>();

    public Equipo(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío");
        }
        this.nombre = nombre;
    }

    /**
     * Agrega un personaje. Si estaba en otro equipo, primero sale de ese (cambio de equipo).
     *
     * @param personaje personaje a agregar
     * @throws IllegalStateException si el equipo ya está lleno
     */
    public void agregar(Personaje personaje) {
        if (personaje == null) {
            throw new IllegalArgumentException("El personaje no puede ser nulo");
        }
        if (miembros.contains(personaje)) {
            return;
        }
        if (miembros.size() >= MAX_MIEMBROS) {
            throw new IllegalStateException("El equipo " + nombre + " ya tiene " + MAX_MIEMBROS
                    + " miembros; no se puede agregar a " + personaje.getNombre());
        }
        Equipo anterior = personaje.getEquipo();
        if (anterior != null) {
            anterior.quitar(personaje);
        }
        miembros.add(personaje);
        personaje.setEquipo(this);
    }

    public void quitar(Personaje personaje) {
        if (miembros.remove(personaje)) {
            personaje.setEquipo(null);
        }
    }

    /**
     * Deja a todos los miembros sin equipo. Los personajes no se eliminan.
     */
    public void disolver() {
        for (Personaje personaje : miembros) {
            personaje.setEquipo(null);
        }
        miembros.clear();
    }

    public boolean hayVivos() {
        for (Personaje personaje : miembros) {
            if (personaje.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * @return los miembros como lista de solo lectura
     */
    public List<Personaje> getMiembros() {
        return Collections.unmodifiableList(miembros);
    }
}
