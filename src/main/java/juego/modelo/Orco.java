package juego.modelo;

/**
 * Orco: ataque = fuerza + nivel.
 */
public class Orco extends Enemigo {
    private final int fuerza;

    public Orco(String nombre, int vidaMaxima, int nivel, int fuerza) {
        super(nombre, vidaMaxima, nivel);
        if (fuerza < 0) {
            throw new IllegalArgumentException("La fuerza no puede ser negativa");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int calcularAtaque() {
        return fuerza + nivel;
    }
}
