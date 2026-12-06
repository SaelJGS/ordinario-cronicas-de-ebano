package juego.modelo;

import juego.objetos.Suelo;

/**
 * Arquero: cada ataque gasta una flecha. Ataque = punteria + nivel.
 * Sin flechas, su ataque es 0.
 */
public class Arquero extends Personaje {
    private final int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, Suelo suelo,
            int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario, suelo);
        if (punteria < 0 || flechas < 0) {
            throw new IllegalArgumentException("La puntería y las flechas no pueden ser negativas");
        }
        this.punteria = punteria;
        this.flechas = flechas;
    }

    @Override
    public int calcularAtaque() {
        if (flechas == 0) {
            return 0;
        }
        flechas--;
        return punteria + nivel;
    }

    public int getFlechas() {
        return flechas;
    }
}
