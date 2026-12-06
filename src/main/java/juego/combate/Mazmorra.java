package juego.combate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import juego.modelo.Combatiente;
import juego.modelo.Enemigo;
import juego.modelo.Personaje;

/**
 * Mazmorra donde un equipo pelea contra enemigos por rondas (R5).
 * <p>
 * En cada ronda, primero cada personaje vivo ataca al primer enemigo vivo y después cada
 * enemigo vivo ataca al primer personaje vivo. Cada ataque queda en el historial.
 * Al terminar, el equipo se disuelve.
 */
public class Mazmorra {
    private final String nombre;
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final List<RegistroCombate> historial = new ArrayList<>();
    private int ronda = 0;

    /**
     * @param nombre   nombre de la mazmorra
     * @param equipo   equipo con al menos un personaje
     * @param enemigos al menos un enemigo
     * @throws IllegalArgumentException si algún dato es inválido
     */
    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la mazmorra no puede estar vacío");
        }
        if (equipo == null || equipo.getMiembros().isEmpty()) {
            throw new IllegalArgumentException("Para entrar a la mazmorra el equipo debe tener al menos un personaje");
        }
        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("La mazmorra necesita al menos un enemigo");
        }
        this.nombre = nombre;
        this.equipo = equipo;
        this.enemigos = new ArrayList<>(enemigos);
    }

    /**
     * Ejecuta una sola ronda, para poder usar pociones entre rondas.
     *
     * @throws IllegalStateException si la mazmorra ya terminó
     */
    public void ejecutarRonda() {
        if (estaTerminada()) {
            throw new IllegalStateException("La mazmorra " + nombre + " ya terminó");
        }
        ronda++;

        for (Personaje personaje : equipo.getMiembros()) {
            Enemigo objetivo = primerEnemigoVivo();
            if (objetivo == null) {
                break;
            }
            if (personaje.estaVivo()) {
                registrar(personaje, objetivo, personaje.atacar(objetivo));
            }
        }

        for (Enemigo enemigo : enemigos) {
            Personaje objetivo = primerPersonajeVivo();
            if (objetivo == null) {
                break;
            }
            if (enemigo.estaVivo()) {
                registrar(enemigo, objetivo, enemigo.atacar(objetivo));
            }
        }

        if (estaTerminada()) {
            equipo.disolver();
        }
    }

    /**
     * @return {@code true} si ya no quedan personajes vivos o enemigos vivos
     */
    public boolean estaTerminada() {
        return !equipo.hayVivos() || primerEnemigoVivo() == null;
    }

    /**
     * @return el historial como lista de solo lectura
     */
    public List<RegistroCombate> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public int getRonda() {
        return ronda;
    }

    public String getNombre() {
        return nombre;
    }

    private void registrar(Combatiente atacante, Combatiente objetivo, int dano) {
        historial.add(new RegistroCombate(ronda, atacante.getNombre(), objetivo.getNombre(), dano));
    }

    private Enemigo primerEnemigoVivo() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                return enemigo;
            }
        }
        return null;
    }

    private Personaje primerPersonajeVivo() {
        for (Personaje personaje : equipo.getMiembros()) {
            if (personaje.estaVivo()) {
                return personaje;
            }
        }
        return null;
    }
}
