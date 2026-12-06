package juego.combate;

/**
 * Registro inmutable de un ataque: ronda, atacante, objetivo y daño.
 * <p>
 * Guarda nombres y no objetos, para que el registro no cambie aunque los combatientes
 * sigan recibiendo daño.
 *
 * @param ronda    número de ronda (1 o más)
 * @param atacante nombre de quien atacó
 * @param objetivo nombre de quien recibió el ataque
 * @param dano     daño causado
 */
public record RegistroCombate(int ronda, String atacante, String objetivo, int dano) {

    public RegistroCombate {
        if (ronda < 1) {
            throw new IllegalArgumentException("La ronda debe ser al menos 1");
        }
        if (atacante == null || objetivo == null) {
            throw new IllegalArgumentException("El atacante y el objetivo son obligatorios");
        }
        if (dano < 0) {
            throw new IllegalArgumentException("El daño no puede ser negativo");
        }
    }

    @Override
    public String toString() {
        return "Ronda " + ronda + ": " + atacante + " atacó a " + objetivo + " y causó " + dano + " de daño";
    }
}
