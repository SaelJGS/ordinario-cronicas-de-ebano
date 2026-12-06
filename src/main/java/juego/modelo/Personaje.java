package juego.modelo;

public abstract class Personaje extends Combatiente {

    protected Personaje(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }
}
