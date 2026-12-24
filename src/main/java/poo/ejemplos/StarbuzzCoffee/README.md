# Starbuzz Coffee

Este ejemplo implementa el sistema de pedidos de una cafetería mediante el **patrón Decorator**.
Permite combinar una bebida base con distintos condimentos
sin crear una clase diferente para cada combinación posible.

El proyecto está basado en el ejemplo clásico de Starbuzz Coffee de *Head First Design Patterns*.

## Objetivo

`Beverage` representa el componente común de todas las bebidas. Las bebidas
concretas definen su descripción y costo base, mientras que `CondimentDecorator`
envolverá una bebida y agregará su propio costo y descripción.

De este modo, una bebida puede decorarse varias veces:

```java
Beverage beverage = new Espresso();
beverage =new

Mocha(beverage);

beverage =new

Whip(beverage);
```

Cada decorador conserva una referencia a la bebida original y delega o modifica
el comportamiento recibido.

## Patrones y conceptos utilizados

- **Decorator:** agrega responsabilidades dinámicamente a un objeto.
- **Composición:** los decoradores contienen otra instancia de `Beverage`.
- **Herencia:** todas las bebidas y decoradores siguen siendo objetos `Beverage`.
- **Polimorfismo:** cualquier decoración puede utilizarse como una bebida.
- **Principio Open/Closed:** es posible agregar nuevos condimentos sin modificar
  las bebidas ni los decoradores existentes.

## Bebidas disponibles

| Clase        | Costo base |
|--------------|------------|
| `Espresso`   | $1.99      |
| `HouseBlend` | $0.89      |
| `DarkRoast`  | $0.99      |
| `Decaf`      | $1.05      |

Las bebidas están dentro del subpaquete `poo.ejemplos.StarbuzzCoffee.beverage`.

## Condimentos disponibles

| Clase   |  TALL | GRANDE | VENTI |
|---------|------:|-------:|------:|
| `Milk`  | $0.05 |  $0.07 | $0.10 |
| `Mocha` | $0.20 |  $0.25 | $0.30 |
| `Soy`   | $0.10 |  $0.15 | $0.20 |
| `Whip`  | $0.10 |  $0.15 | $0.20 |

Los condimentos están dentro del subpaquete
`poo.ejemplos.StarbuzzCoffee.condiment`.

## Tamaños

`Beverage.Size` define los tamaños `TALL`, `GRANDE` y `VENTI`. El tamaño base
`TALL` no agrega costo. Las variantes `GRANDE` y `VENTI` agregan `$0.15` y
`$0.20`, respectivamente.

El tamaño se asigna a la bebida base antes de agregar decoradores:

```java
Beverage beverage = new Espresso(Size.VENTI);
beverage =new

Mocha(beverage);

beverage =new

Whip(beverage);
```

Los decoradores consultan el tamaño de la bebida envuelta para calcular su costo.

## Clases principales

| Clase                                          | Responsabilidad                                                           |
|------------------------------------------------|---------------------------------------------------------------------------|
| `Beverage`                                     | Define la descripción, el tamaño y el contrato `cost()`.                  |
| `CondimentDecorator`                           | Actúa como clase base para los condimentos y conserva la bebida decorada. |
| `Espresso`, `HouseBlend`, `DarkRoast`, `Decaf` | Implementan bebidas concretas y sus costos base.                          |
| `Milk`, `Mocha`, `Soy`, `Whip`                 | Decoradores que agregan descripción y costo según el tamaño.              |
| `StarbuzzCoffee`                               | Contiene el punto de entrada y muestra pedidos de ejemplo.                |

## Ejecución

El punto de entrada es `poo.ejemplos.StarbuzzCoffee.StarbuzzCoffee`.

El ejemplo crea un Espresso, cambia su tamaño a `VENTI`, le agrega Mocha y Whip,
e imprime la descripción y el costo de cada pedido. Puede ejecutarse con:

```bash
java -cp target/classes poo.ejemplos.StarbuzzCoffee.StarbuzzCoffee
```

La salida esperada comienza con:

```text
Welcome to Starbuzz Coffee!
TALL Espresso Coffee $1.99
VENTI Espresso Coffee $2.19
VENTI Espresso Coffee, Mocha $2.49
VENTI Espresso Coffee, Mocha, Whip $2.69
```

## Ejemplo de cálculo

```java
Beverage beverage = new Espresso(Size.VENTI); // $2.19
beverage =new

Mocha(beverage);               // $0.30

beverage =new

Whip(beverage);                // $0.20

System.out.

println(beverage.description());
    System.out.

println(beverage.cost());          // $2.69
```

## Ejemplo de extensión

Para agregar un nuevo condimento, cree una clase que extienda
`CondimentDecorator`:

```java
public class Caramel extends CondimentDecorator {

    public Caramel(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String description() {
        return beverage.description() + ", Caramel";
    }

    @Override
    public double cost() {
        if (beverage.size() == Beverage.Size.TALL) {
            return 0.15 + beverage.cost();
        }
        if (beverage.size() == Beverage.Size.GRANDE) {
            return 0.20 + beverage.cost();
        }
        return 0.25 + beverage.cost();
    }
}
```