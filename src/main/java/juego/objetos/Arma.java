package juego.objetos;

import juego.modelo.Personaje;

/**
 * Arma con daño base. Usarla la equipa y su daño se suma al ataque del personaje.
 */
public class Arma extends Objeto {
    private final int danoBase;

    public Arma(String nombre, double peso, int danoBase) {
        super(nombre, peso);
        if (danoBase < 0) {
            throw new IllegalArgumentException("El daño base no puede ser negativo");
        }
        this.danoBase = danoBase;
    }

    @Override
    public void usar(Personaje personaje) {
        personaje.equiparArma(this);
    }

    public int getDanoBase() {
        return danoBase;
    }

    @Override
    public String toString() {
        return super.toString() + " [daño +" + danoBase + "]";
    }
}
