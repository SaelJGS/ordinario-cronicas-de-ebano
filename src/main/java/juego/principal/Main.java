package juego.principal;

import java.util.List;

import juego.combate.Equipo;
import juego.combate.Mazmorra;
import juego.combate.RegistroCombate;
import juego.modelo.Arquero;
import juego.modelo.Dragon;
import juego.modelo.Enemigo;
import juego.modelo.Guerrero;
import juego.modelo.Mago;
import juego.modelo.Orco;
import juego.modelo.Personaje;
import juego.objetos.Arma;
import juego.objetos.Pocion;
import juego.objetos.Suelo;

/**
 * Demostración de Crónicas de Ébano (R7).
 */
public class Main {

    /**
     * Ejecuta el escenario completo: inventarios, equipo, mazmorra, combate e historial.
     *
     * @param args no se usan
     */
    public static void main(String[] args) {
        titulo("1. Personajes, objetos e inventarios");
        Suelo suelo = new Suelo();
        Guerrero barbaro = new Guerrero("Bárbaro", 120, 3, 20.0, suelo, 15);
        Mago magoFuego = new Mago("Mago de Fuego", 80, 4, 10.0, suelo, 12, 30);
        Arquero arqueroMagico = new Arquero("Arquero Mágico", 90, 3, 15.0, suelo, 14, 5);
        List<Personaje> personajes = List.of(barbaro, magoFuego, arqueroMagico);

        Arma espada = new Arma("Espada del Rey Bárbaro", 8.0, 10);
        Pocion elixir = new Pocion("Elixir", 1.0, 30);
        Pocion elixirOscuro = new Pocion("Elixir Oscuro", 2.0, 60);

        barbaro.getInventario().agregar(espada);
        barbaro.getInventario().agregar(elixir);
        magoFuego.getInventario().agregar(elixirOscuro);
        barbaro.usarObjeto(espada);

        for (Personaje personaje : personajes) {
            System.out.println(personaje + " | nivel " + personaje.getNivel()
                    + " | inventario " + personaje.getInventario().getPesoActual()
                    + "/" + personaje.getInventario().getCapacidadMaxima() + " kg: "
                    + personaje.getInventario().listar());
        }
        System.out.println("Bárbaro equipó " + barbaro.getArmaEquipada());

        System.out.println("\nIntentando meter un cañón de 15 kg en el inventario del Mago de Fuego (10 kg)...");
        try {
            magoFuego.getInventario().agregar(new Arma("Cañón", 15.0, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("  Excepción capturada: " + e.getMessage());
        }

        titulo("2. Equipo y mazmorra");
        Equipo clan = new Equipo("El Clan");
        for (Personaje personaje : personajes) {
            clan.agregar(personaje);
        }
        System.out.println("Equipo " + clan.getNombre() + ": " + clan.getMiembros());

        System.out.println("\nIntentando agregar a un cuarto personaje...");
        try {
            clan.agregar(new Guerrero("Montapuercos", 110, 2, 20.0, suelo, 14));
        } catch (IllegalStateException e) {
            System.out.println("  Excepción capturada: " + e.getMessage());
        }

        Orco orcoGigante = new Orco("Orco Gigante", 80, 3, 12);
        Dragon dragonInfernal = new Dragon("Dragón Infernal", 150, 5, 20);
        List<Enemigo> enemigos = List.of(orcoGigante, dragonInfernal);
        Mazmorra arena = new Mazmorra("Arena de Ébano", clan, enemigos);
        System.out.println("\nMazmorra " + arena.getNombre() + " con enemigos: " + enemigos);
        System.out.println("Ataque del Orco: " + orcoGigante.calcularAtaque()
                + " | Ataque del Dragón: " + dragonInfernal.calcularAtaque());

        titulo("3. Combate por rondas");
        boolean pocionUsada = false;
        int registrosMostrados = 0;
        while (!arena.estaTerminada()) {
            arena.ejecutarRonda();
            System.out.println("\n--- Ronda " + arena.getRonda() + " ---");
            List<RegistroCombate> historial = arena.getHistorial();
            for (int i = registrosMostrados; i < historial.size(); i++) {
                System.out.println("  " + historial.get(i));
            }
            registrosMostrados = historial.size();
            System.out.println("  Estado: " + personajes + " | " + enemigos);
            System.out.println("  Maná del Mago de Fuego: " + magoFuego.getMana() + " | Flechas del Arquero Mágico: " + arqueroMagico.getFlechas());

            if (!pocionUsada && barbaro.estaVivo() && barbaro.getVidaActual() < barbaro.getVidaMaxima()) {
                int vidaAntes = barbaro.getVidaActual();
                barbaro.usarObjeto(elixir);
                pocionUsada = true;
                System.out.println("  >> Bárbaro usa el " + elixir.getNombre() + ": vida " + vidaAntes
                        + " -> " + barbaro.getVidaActual() + ". Inventario: " + barbaro.getInventario().listar());
            }
        }

        titulo("4. Resultado");
        System.out.println("La mazmorra terminó en " + arena.getRonda() + " rondas.");
        if (orcoGigante.estaVivo() || dragonInfernal.estaVivo()) {
            System.out.println("Ganaron los enemigos.");
        } else {
            System.out.println("¡Ganó el equipo!");
        }

        for (Personaje personaje : personajes) {
            if (!personaje.estaVivo()) {
                System.out.println(personaje.getNombre() + " fue eliminado.");
                if (personaje.getInventario() == null) {
                    System.out.println("  Su inventario dejó de existir.");
                }
            }
        }
        System.out.println("Objetos en el suelo: " + suelo.getObjetos());

        System.out.println();
        if (clan.getMiembros().isEmpty()) {
            System.out.println("El equipo " + clan.getNombre() + " se disolvió.");
        }
        Equipo sobrevivientes = new Equipo("Los que Aguantaron");
        for (Personaje personaje : personajes) {
            if (personaje.getEquipo() == null) {
                System.out.println("  " + personaje.getNombre() + " sigue existiendo y no tiene equipo.");
            }
            if (personaje.estaVivo()) {
                sobrevivientes.agregar(personaje);
            }
        }
        System.out.println("Nuevo equipo " + sobrevivientes.getNombre() + ": " + sobrevivientes.getMiembros());

        titulo("5. Historial completo");
        for (RegistroCombate registro : arena.getHistorial()) {
            System.out.println("  " + registro);
        }
    }

    private static void titulo(String texto) {
        System.out.println("\n========== " + texto + " ==========");
    }
}
