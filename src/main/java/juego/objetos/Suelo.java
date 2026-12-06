package juego.objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Suelo del mapa: guarda los objetos que tiran los personajes al morir (R3).
 */
public class Suelo {
    private final List<Objeto> objetos = new ArrayList<>();

    public void agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        objetos.add(objeto);
    }

    /**
     * @return los objetos tirados, como lista de solo lectura
     */
    public List<Objeto> getObjetos() {
        return Collections.unmodifiableList(objetos);
    }
}
