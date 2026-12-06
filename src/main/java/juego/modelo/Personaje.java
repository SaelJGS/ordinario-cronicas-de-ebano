package juego.modelo;

import juego.combate.Equipo;
import juego.objetos.Arma;
import juego.objetos.Inventario;
import juego.objetos.Objeto;
import juego.objetos.Suelo;

/**
 * Personaje controlado por un jugador: un {@link Combatiente} que además tiene inventario,
 * puede equipar un arma y pertenecer a un equipo.
 * <p>
 * <b>Composición:</b> crea su propio {@link Inventario}, que deja de existir cuando muere.
 * <b>Agregación:</b> antes de eso, sus objetos pasan al {@link Suelo}, donde siguen existiendo.
 */
public abstract class Personaje extends Combatiente {
    private Inventario inventario;
    private Equipo equipo;
    private Arma armaEquipada;
    private final Suelo suelo;

    /**
     * @param nombre              nombre del personaje
     * @param vidaMaxima          vida máxima
     * @param nivel               nivel
     * @param capacidadInventario peso máximo de su inventario
     * @param suelo               suelo compartido donde caen sus objetos al morir
     */
    protected Personaje(String nombre, int vidaMaxima, int nivel, double capacidadInventario, Suelo suelo) {
        super(nombre, vidaMaxima, nivel);
        if (suelo == null) {
            throw new IllegalArgumentException("El suelo no puede ser nulo");
        }
        this.suelo = suelo;
        this.inventario = new Inventario(capacidadInventario);
    }

    /**
     * Usa un objeto de su inventario; cada objeto decide su efecto (polimorfismo).
     *
     * @param objeto objeto que debe estar en su inventario
     * @throws IllegalStateException    si el personaje fue eliminado
     * @throws IllegalArgumentException si el objeto no está en su inventario
     */
    public void usarObjeto(Objeto objeto) {
        if (!estaVivo()) {
            throw new IllegalStateException(getNombre() + " fue eliminado y no puede usar objetos");
        }
        if (objeto == null || !inventario.listar().contains(objeto)) {
            throw new IllegalArgumentException(getNombre() + " no tiene ese objeto en su inventario");
        }
        objeto.usar(this);
    }

    /**
     * Equipa un arma; su daño base se suma al ataque. Lo llama {@link Arma#usar(Personaje)}.
     *
     * @param arma arma a equipar
     */
    public void equiparArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("El arma no puede ser nula");
        }
        this.armaEquipada = arma;
    }

    @Override
    /**
     * Sobrescritura: suma el daño base del arma equipada.
     */
    protected int bonusAtaque() {
        if (armaEquipada == null) {
            return 0;
        }
        return armaEquipada.getDanoBase();
    }

    @Override
    /**
     * Sobrescritura (R3): los objetos caen al suelo y el inventario deja de existir.
     */
    protected void alMorir() {
        for (Objeto objeto : inventario.vaciar()) {
            suelo.agregar(objeto);
        }
        inventario = null;
        armaEquipada = null;
    }

    /**
     * @return el inventario, o {@code null} si el personaje fue eliminado
     */
    public Inventario getInventario() {
        return inventario;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    /**
     * Actualiza el equipo actual. Solo debe llamarlo {@link Equipo}.
     *
     * @param equipo nuevo equipo, o {@code null} si queda sin equipo
     */
    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }
}
