package juego.objetos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import juego.modelo.Guerrero;

class InventarioTest {

    @Test
    @DisplayName("El inventario rechaza un objeto que excede su capacidad")
    void rechazaExcesoDeCapacidad() {
        Inventario inventario = new Inventario(10);
        inventario.agregar(new Arma("Espada", 8, 10));

        assertThrows(IllegalArgumentException.class, () -> inventario.agregar(new Arma("Cañón", 5, 12)));
        assertEquals(8, inventario.getPesoActual());
    }

    @Test
    @DisplayName("La poción no pasa la vida máxima y se consume")
    void pocionNoExcedeVidaMaximaYSeConsume() {
        Guerrero guerrero = new Guerrero("Bárbaro", 100, 3, 20, new Suelo(), 15);
        Pocion elixir = new Pocion("Elixir Oscuro", 2, 60);
        guerrero.getInventario().agregar(elixir);
        guerrero.recibirDano(30);

        guerrero.usarObjeto(elixir);

        assertEquals(100, guerrero.getVidaActual());
        assertFalse(guerrero.getInventario().listar().contains(elixir));
    }

    @Test
    @DisplayName("Al eliminar al personaje sus objetos caen al suelo y el inventario deja de existir")
    void alMorirObjetosAlSuelo() {
        Suelo suelo = new Suelo();
        Guerrero guerrero = new Guerrero("Bárbaro", 100, 3, 20, suelo, 15);
        Arma espada = new Arma("Espada del Rey Bárbaro", 8, 10);
        Pocion elixir = new Pocion("Elixir", 1, 30);
        guerrero.getInventario().agregar(espada);
        guerrero.getInventario().agregar(elixir);

        guerrero.recibirDano(1000);

        assertNull(guerrero.getInventario());
        assertTrue(suelo.getObjetos().contains(espada));
        assertTrue(suelo.getObjetos().contains(elixir));
    }
}
