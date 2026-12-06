package juego.modelo;

/**
 * Dragón: ataque = 2 × poderFuego + 3 × nivel. Causa más daño que un Orco.
 */
public class Dragon extends Enemigo {
    private final int poderFuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int poderFuego) {
        super(nombre, vidaMaxima, nivel);
        if (poderFuego < 0) {
            throw new IllegalArgumentException("El poder de fuego no puede ser negativo");
        }
        this.poderFuego = poderFuego;
    }

    @Override
    public int calcularAtaque() {
        return 2 * poderFuego + 3 * nivel;
    }
}
