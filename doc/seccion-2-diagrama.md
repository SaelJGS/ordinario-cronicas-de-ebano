# Sección II. Diseño: diagrama de clases UML 

Diseñe el diagrama clases del enunciado de la Sección II. Debe incluir como mínimo:

- Una **clase abstracta** con al menos un **método abstracto**, y la jerarquía de `Personaje` con sus tres subtipos.
- Las clases `Inventario`, `Objeto` (con sus subtipos), `Equipo` y `Mazmorra`.
- Al menos una relación de **cada** tipo: herencia, asociación, agregación y composición, con **multiplicidades**.
- Atributos con **tipo y visibilidad** (+, -, #) y al menos dos métodos en las clases principales; un método **sobrecargado** señalado con una nota.
- Las clases agrupadas en al menos **dos paquetes**.
- Justifique por qué eligió **agregación o composición** entre `Inventario` y `Objeto`.


## Diagrama de clases

![Diagrama de clases](uml/diagrama_clases.png)

> Archivo editable: [`uml/diagrama_clases.drawio`](uml/diagrama_clases.drawio) (se abre en [draw.io](https://app.diagrams.net)).

## Paquetes

| Paquete | Clases |
|---|---|
| `juego.principal` | Main |
| `juego.combate` | Mazmorra, Equipo, RegistroCombate |
| `juego.modelo` | Combatiente, Personaje, Guerrero, Mago, Arquero, Enemigo, Orco, Dragon |
| `juego.objetos` | Objeto, Arma, Pocion, Inventario, Suelo |

## Clases y métodos abstractos

- `Combatiente` (abstracta): `calcularAtaque()` es abstracto porque cada tipo calcula su ataque de forma distinta.
- `Personaje` y `Enemigo` (abstractas): no existe un personaje o enemigo "genérico".
- `Objeto` (abstracta): `usar(Personaje)` es abstracto porque un Arma se equipa y una Poción cura.

## Método sobrecargado (R6)

En `Combatiente`, señalado con una nota en el diagrama:

- `atacar(Combatiente objetivo)`: ataque normal.
- `atacar(Combatiente objetivo, int bonus)`: ataque con daño extra (por ejemplo, un golpe crítico).

Mismo nombre, **distintos parámetros**: eso es sobrecarga. No hay que confundirla con la sobrescritura (`calcularAtaque()`), donde los parámetros son iguales y cada hijo cambia el comportamiento.

## Justificación: ¿agregación o composición entre Inventario y Objeto?

Elegí **agregación**. El enunciado dice que, cuando un personaje es eliminado, *"su inventario deja de existir, pero los objetos que contenía caen al suelo del mapa"*. Si fuera composición, al destruirse el inventario también se destruirían los objetos. Como los objetos **sobreviven** al inventario y pasan al `Suelo`, la relación es de agregación.

En cambio, entre **Personaje e Inventario sí hay composición**: el personaje crea su propio inventario (no lo recibe de fuera) y, cuando muere, el inventario deja de existir con él.


