# Sección I. Análisis de la problemática.

En el videojuego de rol "Crónicas de Ébano", cada jugador controla un Personaje, que puede ser Guerrero, Mago o Arquero. Todo personaje tiene nombre, vida actual, vida máxima y nivel, puede atacar y recibir daño, pero cada tipo calcula su ataque de forma distinta: el Guerrero depende de su fuerza; el Mago gasta maná para lanzar hechizos; el Arquero depende de su puntería y de las flechas que le quedan.

Los personajes cargan un Inventario con capacidad máxima de peso. En él guardan Objetos, que pueden ser Armas (con daño base) o Pociones (restauran vida y se consumen al usarse). Cuando un personaje es eliminado definitivamente, su inventario deja de existir, pero los objetos que contenía caen al suelo del mapa.

Hasta tres personajes pueden formar un Equipo para entrar a una Mazmorra. Un personaje puede cambiar de equipo, y el equipo se disuelve al terminar la mazmorra sin que desaparezcan los personajes. Los Enemigos (Orco, Dragón) también tienen vida y nivel y atacan, pero no tienen inventario ni pertenecen a equipos. Cada mazmorra registra el historial de combates: quién atacó a quién y cuánto daño causó.

---

### a) Clasifique cada término como clase, atributo o comportamiento (método). Justifique en una línea solo los que considere ambiguos.

| Término | Tipo                                        | Justificación (solo si es ambiguo) |
|---|---------------------------------------------|---|
| Jugador | Clase (externa al sistema)                  | Ambiguo: puede ser la persona real que juega o una clase del programa. Lo interpreto como la persona que **controla** a un Personaje, así que queda fuera del sistema y no lo programo; el Personaje lo representa dentro del juego. Tampoco puede ser la clase padre de Personaje y Enemigo, porque un Dragón no "es un" Jugador. |
| Nombre | Atributo (de Personaje/Enemigo y de Objeto) | |
| Daño | Atributo (de Arma y de RegistroCombate)     | Ambiguo: también es una acción (recibir daño). Lo tomo como atributo porque el sistema necesita guardar el daño base de un arma y cuánto daño causó cada ataque; la acción se modela aparte con el método `recibirDano(int)`. |
| Equipo | Clase                                       | |
| Poción | Clase (clase hija de Objeto)                | |
| Mazmorra | Clase                                       | |
| Fuerza | Atributo (de Guerrero)                      | |
| Historial | Atributo (de Mazmorra)                      | Ambiguo: podría ser una clase. Lo tomo como atributo porque cada mazmorra tiene su propio historial; es una lista de objetos `RegistroCombate`, y la clase es `RegistroCombate` (cada entrada del historial). |
| Enemigo | Clase                                       | |
| Capacidad | Atributo (de Inventario)                    | |

### b) Personaje y Enemigo comparten varios atributos y comportamientos. ¿Propondría una jerarquía que los relacione? Decida, justifique con un criterio de herencia y señale qué elementos serían abstractos.
**Sí** propondría una jerarquía. Me baso en juegos como Minecraft, donde tanto el jugador como los enemigos son "entidades" que pelean. Por eso propongo una superclase **abstracta** `Combatiente`, de la que heredan `Personaje` y `Enemigo`.

- **Lo que comparten** (va en `Combatiente`): atributos `nombre`, `vidaActual`, `vidaMaxima` y `nivel`; métodos `recibirDano(int)`, `estaVivo()` y `atacar(Combatiente)`.
- **Lo que no comparten** (se queda en `Personaje`): inventario y equipo.

**Criterio de herencia :**
- Un Personaje **es un** Combatiente 
- Un Enemigo **es un** Combatiente

Como Personaje y Enemigo **son los dos** Combatientes, un solo método `atacar(Combatiente objetivo)` sirve para todos: un personaje puede atacar a un enemigo y un enemigo a un personaje con el mismo método. El método no necesita saber qué tipo de objeto es el objetivo (no usa `instanceof`) ni convertirlo a otro tipo (no usa casting), porque todo Combatiente sabe recibir daño.

**Elementos abstractos:**
- La clase `Combatiente`, porque en el juego no existe un "combatiente" a secas: siempre es un Guerrero, un Mago, un Orco, etc. (también `Personaje` y `Enemigo`, por la misma razón).
- El método `calcularAtaque()`, porque cada tipo lo calcula distinto (fuerza, maná, flechas…). En cambio, `atacar()` no es abstracto: todos atacan igual (calculan su ataque y se lo aplican al objetivo con `recibirDano`); solo cambia la fórmula.

### c) El enunciado tiene al menos una ambigüedad. Identifíquela, diga cómo la interpreta y cómo afecta su diseño.

#### Ambigüedad principal: ¿qué significa "eliminado definitivamente"?

- **Cuál es:** el enunciado dice *"cuando un personaje es eliminado **definitivamente**"*. Esto se puede interpretar como que existe más de un estado (por ejemplo, derrumbado o inconsciente y luego revivir), o solo como otra forma de decir que su vida llegó a 0.
- **Cómo la interpreto:** en mi versión no existe revivir. Un personaje queda eliminado **en cuanto su vida llega a 0**.
- **Cómo afecta mi diseño:**
  - `estaVivo()` solo revisa que la vida sea mayor que 0; no necesito un atributo extra como `inconsciente`.
  - En el momento en que la vida llega a 0, los objetos del inventario se tiran al `Suelo` y el inventario deja de existir (composición Personaje–Inventario, agregación Inventario–Objeto).
  - No hay método `revivir()`.
  - Si hubiera interpretado que sí se puede revivir, el inventario no podría destruirse al llegar a 0 y necesitaría dos estados distintos, lo que complica el diseño.

#### Otras ambigüedades y cómo las manejo

| # | Ambigüedad | Mi interpretación | Cómo afecta mi diseño |
|---|---|---|---|
| 1 | *"**Hasta** tres personajes pueden formar un Equipo"*: hay máximo, pero no mínimo. | Un equipo puede tener de 1 a 3 personajes. Para entrar a una mazmorra debe tener **al menos un** personaje. | `Equipo.agregar()` lanza una excepción si ya hay 3. El constructor de `Mazmorra` lanza una excepción si el equipo está vacío. |
| 2 | *"Un personaje puede cambiar de equipo"*: no dice si a cualquier equipo ni cuántos puede tener a la vez. | Un personaje pertenece a **un solo** equipo a la vez. | `Personaje` guarda una referencia a su equipo actual. Al agregarlo a otro equipo, primero sale del anterior (R4). |
| 3 | No dice qué pasa con un personaje que muere **dentro** de un equipo. | Sigue en el equipo, pero ya no ataca ni puede ser atacado. | En cada ronda, `Mazmorra` solo toma en cuenta a los combatientes con `estaVivo()`. |
| 4 | No dice el **orden de ataque** en cada ronda ni a quién ataca cada uno. | En cada ronda, primero cada personaje vivo ataca al primer enemigo vivo, y después cada enemigo vivo ataca al primer personaje vivo. | El combate es predecible, lo que facilita las pruebas JUnit de `Mazmorra`. |
| 5 | Las **Armas** tienen daño base, pero las fórmulas de ataque no las mencionan. | Usar un arma la **equipa**. Su daño base se suma al ataque del personaje; las fórmulas de cada clase no cambian. | `Arma.usar(Personaje)` equipa el arma. Se documenta en el README. |
| 6 | No dice **cuándo** se pueden usar las pociones durante el combate. | Una poción se puede usar **entre rondas**. | `Mazmorra` permite ejecutar **una ronda a la vez**, para que el `Main` pueda usar una poción entre rondas (R7). |
| 7 | No dice cuánto **maná** o cuántas **flechas** tienen al inicio, ni si se recuperan. | Se indican al crear al Mago o al Arquero y **no se recuperan**. | El maná y las flechas se reciben en el constructor; solo disminuyen al atacar. |
| 8 | No dice si los objetos del **suelo** se pueden recoger. | Los objetos en el suelo **solo se pueden consultar**; recogerlos queda fuera del alcance. | La clase `Suelo` guarda los objetos y tiene un método para listarlos. |
| 9 | No dice si el **nivel** puede subir. | El nivel es fijo; no hay sistema de experiencia. | `nivel` se asigna en el constructor y no tiene método para subirlo. |
| 10 | Solo dice que el Dragón causa más daño que el Orco, sin dar fórmulas. | Defino fórmulas propias para cada enemigo, donde el Dragón siempre pega más. | Cada enemigo implementa su propio `calcularAtaque()`; las fórmulas se documentan en el README. |
