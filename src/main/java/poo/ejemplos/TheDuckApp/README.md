# The Duck App

Este ejemplo demuestra el **patrón Strategy** mediante diferentes tipos de patos que
comparten comportamientos comunes, pero pueden volar y graznar de maneras distintas.

El proyecto está basado en el ejemplo clásico de patos de
*Head First Design Patterns*.

## Objetivo

Las capacidades que varían se separan de la clase `Duck` y se encapsulan en objetos
especializados. `Duck` delega el vuelo a `FlyBehavior` y el sonido a `QuackBehavior`,
por lo que puede reutilizarse con comportamientos nuevos sin modificar su jerarquía.

Esta composición permite cambiar el comportamiento de un pato durante la ejecución,
mediante los métodos `setFlyBehavior()` y `setQuackBehavior()`.

## Patrones y conceptos utilizados

- **Strategy:** encapsula algoritmos o comportamientos intercambiables.
- **Composición:** cada pato contiene referencias a sus estrategias de vuelo y graznido.
- **Polimorfismo:** las implementaciones concretas se usan a través de las interfaces
  `FlyBehavior` y `QuackBehavior`.
- **Extensibilidad:** se pueden agregar nuevos tipos de vuelo o graznido sin alterar
  las clases existentes.
- **Herencia:** `Duck` proporciona la estructura y el comportamiento común a sus subclases.

## Comportamientos disponibles

### Vuelo

| Clase | Comportamiento |
| --- | --- |
| `FlyWithWings` | El pato vuela con alas. |
| `FlyNoWay` | El pato no puede volar. |
| `FlyRockeredPowered` | El pato vuela usando un comportamiento impulsado por cohetes. |

### Graznido

| Clase | Comportamiento |
| --- | --- |
| `Quack` | Produce un graznido normal. |
| `Squeak` | Produce un graznido similar al de un pato de goma. |
| `MuteQuack` | No produce ningún sonido. |

## Tipos de pato

| Clase | Comportamiento inicial |
| --- | --- |
| `MallardDuck` | Vuelo con alas y graznido normal. |
| `RedHeadDuck` | Vuelo con alas y graznido normal. |
| `ModelDuck` | No puede volar y produce un graznido normal. |
| `RubberDuck` | No puede volar y produce un graznido de goma. |
| `DecoyDuck` | No puede volar y no produce ningún sonido. |
| `WoodDuck` | Utiliza los comportamientos predeterminados de `Duck` hasta que se configuran. |

## Funcionamiento

1. `Duck` declara referencias a `FlyBehavior` y `QuackBehavior`.
2. La clase abstracta asigna por defecto `FlyNoWay` y `MuteQuack`.
3. Cada subclase concreta reemplaza esas referencias en su constructor cuando corresponde.
4. `performFly()` delega la ejecución en el objeto `FlyBehavior` actual.
5. `performQuack()` delega la ejecución en el objeto `QuackBehavior` actual.
6. `setFlyBehavior()` y `setQuackBehavior()` permiten cambiar las estrategias en ejecución.

La clase base también proporciona `swim()` y una implementación predeterminada de
`display()`. Las subclases pueden sobrescribir `display()` para describirse.

## Ejecución

El punto de entrada es `poo.ejemplos.TheDuckApp.DuckSimulator`.

El simulador crea diferentes tipos de pato y ejecuta sus operaciones de presentación,
graznido y vuelo. También demuestra cambios dinámicos de estrategia:

- `ModelDuck` cambia de `FlyNoWay` a `FlyRockeredPowered`.
- `WoodDuck` cambia a `FlyWithWings` y luego a `Quack`.

Puede consultar el diagrama de clases en
[TheDuckAppDiagrama.md](TheDuckAppDiagrama.md).

## Ejemplo de extensión

Para agregar un nuevo comportamiento, cree una clase que implemente la interfaz
correspondiente:

```java
public class FlyFast implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("I'm flying fast!");
    }
}
```

Luego puede asignarlo a cualquier pato existente:

```java
Duck duck = new ModelDuck();
duck.setFlyBehavior(new FlyFast());
duck.performFly();
```
