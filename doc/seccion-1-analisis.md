# Sección I. Análisis

## a) Clasificación de términos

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

## b) Jerarquía entre Personaje y Enemigo


## c) Ambigüedad del enunciado
