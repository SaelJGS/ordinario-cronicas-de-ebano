package juego.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import juego.objetos.Suelo;

class PersonajeTest {
    private Suelo suelo;

    @BeforeEach
    void setUp() {
        suelo = new Suelo();
    }

    @Test
    @DisplayName("Guerrero: ataque = fuerza + 2 x nivel")
    void ataqueGuerrero() {
        Guerrero guerrero = new Guerrero("Bárbaro", 100, 3, 20, suelo, 15);
        assertEquals(15 + 2 * 3, guerrero.calcularAtaque());
    }

    @Test
    @DisplayName("Mago: gasta 10 de maná por hechizo y sin maná ataca 0")
    void ataqueMagoYSinMana() {
        Mago mago = new Mago("Mago de Fuego", 80, 4, 10, suelo, 12, 15);
        assertEquals(2 * 12 + 4, mago.calcularAtaque());
        assertEquals(5, mago.getMana());
        assertEquals(0, mago.calcularAtaque());
    }

    @Test
    @DisplayName("Arquero: gasta 1 flecha por ataque y sin flechas ataca 0")
    void ataqueArqueroYSinFlechas() {
        Arquero arquero = new Arquero("Arquero Mágico", 90, 3, 15, suelo, 14, 1);
        assertEquals(14 + 3, arquero.calcularAtaque());
        assertEquals(0, arquero.getFlechas());
        assertEquals(0, arquero.calcularAtaque());
    }

    @Test
    @DisplayName("recibirDano no deja la vida por debajo de 0")
    void vidaNoBajaDeCero() {
        Guerrero guerrero = new Guerrero("Bárbaro", 100, 3, 20, suelo, 15);
        guerrero.recibirDano(500);
        assertEquals(0, guerrero.getVidaActual());
        assertFalse(guerrero.estaVivo());
    }
}
