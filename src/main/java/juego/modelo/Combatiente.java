package juego.modelo;

/**
 * Superclase abstracta de todo lo que pelea en el juego: {@link Personaje} y {@link Enemigo}.
 * <p>
 * Reúne lo que ambos comparten (nombre, vida, nivel, atacar y recibir daño) para no duplicar
 * código. Como los dos "son un" Combatiente, pueden atacarse entre sí con
 * {@link #atacar(Combatiente)} sin usar {@code instanceof} ni casting.
 */
public abstract class Combatiente {
    private final String nombre;
    private int vidaActual;
    private final int vidaMaxima;
    protected final int nivel;

    /**
     * Crea un combatiente con la vida llena.
     *
     * @param nombre     nombre del combatiente; no puede estar vacío
     * @param vidaMaxima vida máxima; debe ser mayor que 0
     * @param nivel      nivel; debe ser al menos 1
     * @throws IllegalArgumentException si algún dato es inválido
     */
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

    /**
     * Fórmula de ataque propia de cada tipo. Cada clase hija la implementa (sobrescritura).
     *
     * @return el daño base de este combatiente
     */
    public abstract int calcularAtaque();

    /**
     * Daño extra que se suma al ataque. Por defecto es 0; {@link Personaje} lo sobrescribe
     * para sumar el daño del arma equipada.
     *
     * @return el daño extra
     */
    protected int bonusAtaque() {
        return 0;
    }

    /**
     * Se ejecuta una sola vez, cuando la vida llega a 0. Por defecto no hace nada;
     * {@link Personaje} lo sobrescribe para tirar sus objetos al suelo (R3).
     */
    protected void alMorir() {
    }

    /**
     * Ataca a otro combatiente con un ataque normal.
     * <p>
     * <b>Método sobrecargado (R6):</b> mismo nombre que {@link #atacar(Combatiente, int)},
     * pero distintos parámetros.
     *
     * @param objetivo combatiente que recibe el ataque (Personaje o Enemigo)
     * @return el daño causado
     */
    public int atacar(Combatiente objetivo) {
        return atacar(objetivo, 0);
    }

    /**
     * Ataca a otro combatiente sumando un daño extra (por ejemplo, un golpe crítico).
     * <p>
     * <b>Método sobrecargado (R6):</b> versión de {@link #atacar(Combatiente)} con un parámetro más.
     *
     * @param objetivo combatiente que recibe el ataque
     * @param bonus    daño extra (0 o más)
     * @return el daño causado: {@code calcularAtaque() + bonusAtaque() + bonus}
     * @throws IllegalStateException si el atacante ya fue eliminado
     */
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

    /**
     * Resta vida sin bajar de 0. Si la vida llega a 0 se llama a {@link #alMorir()}.
     *
     * @param cantidad daño recibido (0 o más)
     */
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

    /**
     * Restaura vida sin pasar de la vida máxima. Un combatiente eliminado no se puede curar.
     *
     * @param cantidad vida a restaurar (0 o más)
     * @throws IllegalStateException si el combatiente ya fue eliminado
     */
    public void curar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La curación no puede ser negativa");
        }
        if (!estaVivo()) {
            throw new IllegalStateException(nombre + " fue eliminado y no se puede curar");
        }
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
    }

    /**
     * @return {@code true} si la vida actual es mayor que 0
     */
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
