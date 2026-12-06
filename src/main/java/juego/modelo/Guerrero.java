package juego.modelo;

public class Guerrero extends Personaje {
    private final int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int fuerza) {
        super(nombre, vidaMaxima, nivel);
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
