# Ordinario POO – Crónicas de Ébano (resuelto)

**Sael de Jesús** · Diseño y Programación Orientada a Objetos
Profesor: José Antonio Vergara Camacho · Universidad Veracruzana, campus Coatzacoalcos

Resolución completa del examen ordinario: análisis, diagrama de clases UML y programa en Java.

## Índice

| Sección | Contenido |
|---|--|
| [Sección I. Análisis](doc/seccion-1-analisis.md) | Clasificación de términos, jerarquía entre Personaje y Enemigo, y ambigüedades del enunciado |
| [Sección II. Diagrama UML](doc/seccion-2-diagrama.md) | Diagrama de clases ([imagen](doc/uml/diagrama_clases.png) · [draw.io](doc/uml/diagrama_clases.drawio)) y justificación de relaciones |
| [Sección III. Código](src/main/java/juego) | Programa en Java 17 con Maven y pruebas JUnit 5 |
| [Video explicativo](https://drive.google.com/file/d/1fOrG4QTSgX-3hBWHgNk0gO5nVOSbpEJd/view?usp=sharing) | Explicación paso a paso de la solución y de los conceptos de POO aplicados |

bién se puede abrir en IntelliJ como proyecto Maven y ejecutar `Main.java` o las pruebas de `src/test/java`.

## Capturas de ejecución

Ejecución real en IntelliJ IDEA (Java 26, compilado para Java 17).

| # | Captura | Qué muestra | Requerimientos |
|:-:|---|---|:-:|
| 1 | [Inventarios y equipo](#1-inventarios-y-equipo) | Personajes con su inventario, arma equipada y las dos excepciones capturadas | R2 · R4 |
| 2 | [Combate por rondas](#2-combate-por-rondas) | Ataques registrados, uso de poción entre rondas y Mago sin maná | R1 · R5 |
| 3 | [Resultado](#3-resultado) | Personaje eliminado, objeto en el suelo y equipo disuelto | R3 · R4 |
| 4 | [Historial completo](#4-historial-completo) | Lista de `RegistroCombate` de toda la mazmorra | R5 |
| 5 | [Pruebas JUnit](#5-pruebas-junit) | 11 pruebas en verde | R8 |

### 1. Inventarios y equipo

- El **Bárbaro** equipa la *Espada del Rey Bárbaro* (+10 de daño).
- Un **Cañón de 15 kg** no cabe en el inventario de 10 kg del Mago → `IllegalArgumentException` capturada.
- **Montapuercos** intenta entrar como 4.º miembro de *El Clan* → `IllegalStateException` capturada.

![Inventarios, arma equipada y excepciones](doc/capturas/01-main-inventarios-y-equipo.png)

### 2. Combate por rondas

- Cada ronda atacan primero los personajes y luego los enemigos; cada ataque queda registrado.
- El Bárbaro usa el **Elixir** entre rondas: vida 50 → 80, y la poción desaparece del inventario.
- En la ronda 4 el **Mago de Fuego se queda sin maná** y su ataque es 0.

![Combate por rondas](doc/capturas/02-main-combate.png)

### 3. Resultado

- El **Bárbaro fue eliminado**: su inventario deja de existir y su espada **cae al suelo**.
- *El Clan* **se disuelve**, pero los tres personajes siguen existiendo.
- Los sobrevivientes forman un equipo nuevo: *Los que Aguantaron*.

![Resultado de la mazmorra](doc/capturas/03-main-resultado.png)

### 4. Historial completo

Registro inmutable de cada ataque: ronda, atacante, objetivo y daño.

![Historial de combate](doc/capturas/04-main-historial.png)

### 5. Pruebas JUnit

**11 de 11 pruebas pasan**, una por cada ejemplo que pide el examen en R8.

![Pruebas JUnit en verde](doc/capturas/05-pruebas-junit.png)

## Estructura

```
src/main/java/juego/
├── principal/  Main
├── modelo/     Combatiente, Personaje, Guerrero, Mago, Arquero, Enemigo, Orco, Dragon
├── objetos/    Objeto, Arma, Pocion, Inventario, Suelo
└── combate/    Equipo, Mazmorra, RegistroCombate
src/test/java/juego/
├── modelo/     PersonajeTest
├── objetos/    InventarioTest
└── combate/    EquipoTest, MazmorraTest
```

## Requerimientos

| Req. | Qué pide | Dónde está |
|---|---|---|
| R1 | Personajes y enemigos que se atacan por el tipo base, sin `instanceof` ni casting | `Combatiente`, `Personaje`, `Enemigo` y subclases |
| R2 | Objetos e inventario con capacidad; excepción si se excede | `Objeto`, `Arma`, `Pocion`, `Inventario` |
| R3 | Al morir, el inventario deja de existir y los objetos caen al suelo | `Personaje.alMorir()`, `Suelo` |
| R4 | Equipos de máximo 3, cambio de equipo y disolución | `Equipo` |
| R5 | Mazmorra por rondas con historial inmutable de solo lectura | `Mazmorra`, `RegistroCombate` |
| R6 | Método sobrecargado | `Combatiente.atacar(Combatiente)` y `atacar(Combatiente, int)` |
| R7 | Programa de demostración | `Main` |
| R8 | Al menos 4 pruebas unitarias | 11 pruebas en `src/test/java` |

## Decisiones de diseño

- **Superclase abstracta `Combatiente`:** Personaje y Enemigo "son un" Combatiente, pero un Enemigo no "es un" Personaje (no tiene inventario ni equipo). Así se evita duplicar código.
- **Polimorfismo:** `atacar(Combatiente)` se escribe una sola vez; cada clase implementa `calcularAtaque()`. `Personaje` sobrescribe `bonusAtaque()` (arma equipada) y `alMorir()` (objetos al suelo), por lo que no se usa `instanceof`.
- **Composición** Personaje–Inventario (el personaje lo crea) y **agregación** Inventario–Objeto (los objetos sobreviven al inventario).
- **`RegistroCombate` es un `record`** inmutable que guarda nombres, no referencias. Las listas se exponen con `Collections.unmodifiableList`.
- **Excepciones estándar:** `IllegalArgumentException` (datos inválidos o inventario lleno) e `IllegalStateException` (equipo lleno, combatiente eliminado, mazmorra terminada).

### Fórmulas de ataque

| Tipo | Fórmula |
|---|---|
| Guerrero | fuerza + 2 × nivel |
| Mago | 2 × poderMagico + nivel; gasta 10 de maná (sin maná: 0) |
| Arquero | punteria + nivel; gasta 1 flecha (sin flechas: 0) |
| Orco | fuerza + nivel |
| Dragón | 2 × poderFuego + 3 × nivel |

Si el personaje tiene un arma equipada, su daño base se suma al ataque.

### Interpretaciones del enunciado

- "Eliminado definitivamente" significa que la vida llega a 0; no existe revivir.
- Un equipo tiene de 1 a 3 personajes para entrar a una mazmorra; un personaje está en un solo equipo a la vez.
- En cada ronda atacan primero los personajes y después los enemigos, cada uno al primer rival vivo.
- Las pociones se usan entre rondas; el maná y las flechas no se recuperan.

El detalle completo está en la [Sección I](doc/seccion-1-analisis.md).
