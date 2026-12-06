package juego.modelo;

import juego.objetos.Suelo;

/**
 * Guerrero: su ataque depende de su fuerza. Ataque = fuerza + 2 × nivel.
 */
public class Guerrero extends Personaje {
    private final int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, Suelo suelo,
            int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario, suelo);
        if (fuerza < 0) {
            throw new IllegalArgumentException("La fuerza no puede ser negativa");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int calcularAtaque() {
        return fuerza + 2 * nivel;
    }

    public int getFuerza() {
        return fuerza;
    }
}
