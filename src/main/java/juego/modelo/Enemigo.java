package juego.modelo;

/**
 * Enemigo del juego. Es un {@link Combatiente}, pero no hereda de {@link Personaje}
 * porque no tiene inventario ni pertenece a equipos.
 */
public abstract class Enemigo extends Combatiente {

    protected Enemigo(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }
}
