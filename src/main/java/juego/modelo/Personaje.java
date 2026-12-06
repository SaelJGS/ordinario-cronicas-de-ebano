package juego.modelo;

import juego.combate.Equipo;
import juego.objetos.Arma;
import juego.objetos.Inventario;
import juego.objetos.Objeto;
import juego.objetos.Suelo;

public abstract class Personaje extends Combatiente {
    private Inventario inventario;
    private Equipo equipo;
    private Arma armaEquipada;
    private final Suelo suelo;

    protected Personaje(String nombre, int vidaMaxima, int nivel, double capacidadInventario, Suelo suelo) {
        super(nombre, vidaMaxima, nivel);
        if (suelo == null) {
            throw new IllegalArgumentException("El suelo no puede ser nulo");
        }
        this.suelo = suelo;
        this.inventario = new Inventario(capacidadInventario);
    }

    public void usarObjeto(Objeto objeto) {
        if (!estaVivo()) {
            throw new IllegalStateException(getNombre() + " fue eliminado y no puede usar objetos");
        }
        if (objeto == null || !inventario.listar().contains(objeto)) {
            throw new IllegalArgumentException(getNombre() + " no tiene ese objeto en su inventario");
        }
        objeto.usar(this);
    }

    public void equiparArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("El arma no puede ser nula");
        }
        this.armaEquipada = arma;
    }

    @Override
    protected int bonusAtaque() {
        if (armaEquipada == null) {
            return 0;
        }
        return armaEquipada.getDanoBase();
    }

    @Override
    protected void alMorir() {
        for (Objeto objeto : inventario.vaciar()) {
            suelo.agregar(objeto);
        }
        inventario = null;
        armaEquipada = null;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }
}
