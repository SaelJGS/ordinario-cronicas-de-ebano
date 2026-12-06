package juego.objetos;

import juego.modelo.Personaje;

/**
 * Poción que restaura vida sin pasar de la vida máxima y se consume al usarla.
 */
public class Pocion extends Objeto {
    private final int vidaRestaurada;

    public Pocion(String nombre, double peso, int vidaRestaurada) {
        super(nombre, peso);
        if (vidaRestaurada <= 0) {
            throw new IllegalArgumentException("La vida restaurada debe ser mayor que 0");
        }
        this.vidaRestaurada = vidaRestaurada;
    }

    @Override
    public void usar(Personaje personaje) {
        personaje.curar(vidaRestaurada);
        personaje.getInventario().quitar(this);
    }

    public int getVidaRestaurada() {
        return vidaRestaurada;
    }

    @Override
    public String toString() {
        return super.toString() + " [+" + vidaRestaurada + " vida]";
    }
}
