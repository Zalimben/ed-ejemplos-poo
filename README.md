# Ejemplos POO, patrones y principios de diseño en Java

Este repositorio tiene como objetivo **enseñar Programación Orientada a Objetos (POO), patrones de diseño y principios de diseño de software** mediante ejemplos prácticos en Java.

El código está organizado en paquetes temáticos para facilitar el estudio de conceptos fundamentales como
encapsulamiento, abstracción, herencia, polimorfismo e interfaces. Los ejemplos también muestran cómo aplicar
composición, principios de diseño y patrones como Strategy para reducir el acoplamiento y construir soluciones
más flexibles y mantenibles.

Última actualización: 2026-06-23

## Requisitos

- Java 8 (1.8) o superior
- Apache Maven 3.x

## Cómo compilar

```bash
mvn clean package
```

Esto compila el proyecto y genera las clases en `target/classes`.

## Cómo ejecutar los ejemplos

Ejecutar la demo de animales:

```bash
java -cp target/classes poo.ejemplos.Animales.PruebaAnimales
```

Ejecutar la demo de figuras:

```bash
java -cp target/classes poo.ejemplos.Figuras.Prueba
```

Nota: Si es la primera vez, ejecute antes `mvn package` para compilar.

## Cómo ejecutar pruebas

```bash
mvn test
```

## Modificador `final` en Java

El modificador `final` sirve para indicar que algo no puede cambiarse o sobrescribirse después de definido. Puede
aplicarse a variables, métodos y clases:

- Variables (campos o locales): una variable `final` solo puede asignarse una vez. Suele usarse para constantes.
  Ejemplo:
  ```java
  public static final double PI = 3.141592653589793;
  final String especie = "Felis catus"; // no puede reasignarse luego
  ```
  Nota: Si la variable `final` es una referencia a un objeto, no se puede cambiar la referencia, pero sí modificar el
  estado interno del objeto (si no es inmutable).

- Métodos: un método `final` no puede ser sobrescrito (override) por clases hijas.
  ```java
  public class Animal {
      public final String tipo() { return "Animal"; }
  }
  // class Perro extends Animal { @Override String tipo() { ... } } // <- No compila
  ```

- Clases: una clase `final` no puede ser heredada.
  ```java
  public final class Utilidades { /* métodos estáticos */ }
  // class MisUtilidades extends Utilidades { } // <- No compila
  ```

Cuándo usarlo:

- Para constantes: `public static final`.
- Para garantizar que un método no sea alterado por subclases (p. ej., por razones de seguridad o consistencia del
  modelo).
- Para evitar herencia de clases con diseño cerrado o utilitarias.

Relación con este proyecto: puedes marcar como `final` valores que conceptualmente no cambian (por ejemplo, una "
especie" fija de un `Gato`) o métodos que no deberían sobreescribirse en jerarquías concretas.

## Notas

- El código está pensado con fines didácticos.
- La organización por paquetes ayuda a separar ejemplos por tema.
- Algunas clases de prueba (Prueba*/Test*) imprimen resultados por consola para observar el comportamiento.
