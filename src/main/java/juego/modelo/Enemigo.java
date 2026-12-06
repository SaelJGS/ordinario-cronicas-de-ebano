package juego.modelo;

public abstract class Enemigo extends Combatiente {

    protected Enemigo(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }
}
