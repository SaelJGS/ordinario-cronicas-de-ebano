package juego.modelo;

public abstract class Combatiente {
    private final String nombre;
    private int vidaActual;
    private final int vidaMaxima;
    protected final int nivel;

    protected Combatiente(String nombre, int vidaMaxima, int nivel) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida máxima debe ser mayor que 0");
        }
        if (nivel < 1) {
            throw new IllegalArgumentException("El nivel debe ser al menos 1");
        }

        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public abstract int calcularAtaque();

    protected int bonusAtaque() {
        return 0;
    }

    protected void alMorir() {
    }

    public int atacar(Combatiente objetivo) {
        return atacar(objetivo, 0);
    }

    public int atacar(Combatiente objetivo, int bonus) {
        if (objetivo == null) {
            throw new IllegalArgumentException("El objetivo no puede ser nulo");
        }
        if (bonus < 0) {
            throw new IllegalArgumentException("El bonus no puede ser negativo");
        }
        if (!estaVivo()) {
            throw new IllegalStateException(nombre + " no puede atacar porque fue eliminado");
        }
        int dano = calcularAtaque() + bonusAtaque() + bonus;
        objetivo.recibirDano(dano);
        return dano;
    }

    public void recibirDano(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("El daño no puede ser negativo");
        }
        if (!estaVivo()) {
            return;
        }
        vidaActual = Math.max(0, vidaActual - cantidad);
        if (vidaActual == 0) {
            alMorir();
        }
    }

    public void curar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La curación no puede ser negativa");
        }
        if (!estaVivo()) {
            throw new IllegalStateException(nombre + " fue eliminado y no se puede curar");
        }
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }

    @Override
    public String toString() {
        return nombre + " (vida " + vidaActual + "/" + vidaMaxima + ")";
    }
}
