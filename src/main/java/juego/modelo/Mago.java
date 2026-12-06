package juego.modelo;

import juego.objetos.Suelo;

/**
 * Mago: lanza hechizos gastando {@value #COSTO_HECHIZO} de maná.
 * Ataque = 2 × poderMagico + nivel. Sin maná suficiente, su ataque es 0.
 */
public class Mago extends Personaje {
    public static final int COSTO_HECHIZO = 10;

    private final int poderMagico;
    private int mana;

    public Mago(String nombre, int vidaMaxima, int nivel, double capacidadInventario, Suelo suelo,
            int poderMagico, int mana) {
        super(nombre, vidaMaxima, nivel, capacidadInventario, suelo);
        if (poderMagico < 0 || mana < 0) {
            throw new IllegalArgumentException("El poder mágico y el maná no pueden ser negativos");
        }
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    @Override
    public int calcularAtaque() {
        if (mana < COSTO_HECHIZO) {
            return 0;
        }
        mana -= COSTO_HECHIZO;
        return 2 * poderMagico + nivel;
    }

    public int getMana() {
        return mana;
    }
}
