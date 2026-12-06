package juego.combate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import juego.modelo.Enemigo;
import juego.modelo.Guerrero;
import juego.modelo.Orco;
import juego.objetos.Suelo;

class MazmorraTest {
    private Guerrero barbaro;
    private Equipo clan;

    @BeforeEach
    void setUp() {
        barbaro = new Guerrero("Bárbaro", 100, 3, 20, new Suelo(), 15);
        clan = new Equipo("El Clan");
        clan.agregar(barbaro);
    }

    @Test
    @DisplayName("La mazmorra registra atacante, objetivo y daño de cada ataque")
    void registraCombate() {
        List<Enemigo> enemigos = List.of(new Orco("Orco Gigante", 80, 3, 12));
        Mazmorra arena = new Mazmorra("Arena de Ébano", clan, enemigos);

        arena.ejecutarRonda();

        List<RegistroCombate> historial = arena.getHistorial();
        assertEquals(2, historial.size());
        assertEquals(new RegistroCombate(1, "Bárbaro", "Orco Gigante", 21), historial.get(0));
        assertEquals(new RegistroCombate(1, "Orco Gigante", "Bárbaro", 15), historial.get(1));
    }
}
