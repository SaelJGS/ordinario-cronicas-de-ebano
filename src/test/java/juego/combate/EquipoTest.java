package juego.combate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import juego.modelo.Arquero;
import juego.modelo.Guerrero;
import juego.modelo.Mago;
import juego.objetos.Suelo;

class EquipoTest {
    private Suelo suelo;
    private Guerrero barbaro;
    private Mago magoFuego;
    private Arquero arqueroMagico;

    @BeforeEach
    void setUp() {
        suelo = new Suelo();
        barbaro = new Guerrero("Bárbaro", 100, 3, 20, suelo, 15);
        magoFuego = new Mago("Mago de Fuego", 80, 4, 10, suelo, 12, 30);
        arqueroMagico = new Arquero("Arquero Mágico", 90, 3, 15, suelo, 14, 5);
    }

    @Test
    @DisplayName("El equipo rechaza al cuarto miembro")
    void rechazaCuartoMiembro() {
        Equipo clan = new Equipo("El Clan");
        clan.agregar(barbaro);
        clan.agregar(magoFuego);
        clan.agregar(arqueroMagico);

        Guerrero montapuercos = new Guerrero("Montapuercos", 110, 2, 20, suelo, 14);
        assertThrows(IllegalStateException.class, () -> clan.agregar(montapuercos));
        assertEquals(3, clan.getMiembros().size());
    }

    @Test
    @DisplayName("Al agregar un personaje a otro equipo, deja el anterior")
    void cambioDeEquipo() {
        Equipo a = new Equipo("Clan A");
        Equipo b = new Equipo("Clan B");
        a.agregar(barbaro);

        b.agregar(barbaro);

        assertFalse(a.getMiembros().contains(barbaro));
        assertTrue(b.getMiembros().contains(barbaro));
        assertSame(b, barbaro.getEquipo());
    }

    @Test
    @DisplayName("Disolver el equipo conserva a los personajes, que quedan sin equipo")
    void disolverConservaPersonajes() {
        Equipo clan = new Equipo("El Clan");
        clan.agregar(barbaro);
        clan.agregar(magoFuego);

        clan.disolver();

        assertTrue(clan.getMiembros().isEmpty());
        assertNull(barbaro.getEquipo());
        assertNull(magoFuego.getEquipo());
        assertTrue(barbaro.estaVivo());
        assertTrue(magoFuego.estaVivo());
    }
}
