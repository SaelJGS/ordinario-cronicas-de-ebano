package juego.combate;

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
