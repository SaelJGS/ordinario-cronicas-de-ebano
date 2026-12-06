package juego.combate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import juego.modelo.Combatiente;
import juego.modelo.Enemigo;
import juego.modelo.Personaje;

public class Mazmorra {
    private final String nombre;
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final List<RegistroCombate> historial = new ArrayList<>();
    private int ronda = 0;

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

    public boolean estaTerminada() {
        return !equipo.hayVivos() || primerEnemigoVivo() == null;
    }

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
