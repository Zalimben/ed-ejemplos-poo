# Proyecto de Ejemplos POO

Este proyecto contiene ejemplos de Programación Orientada a Objetos (POO) en Java, organizados en tres paquetes principales.

## Paquete `Animales`

Demuestra herencia, clases abstractas, polimorfismo y el uso de interfaces mediante animales con diferentes formas de desplazamiento.

### Jerarquía principal

- `Animal`: clase abstracta base. Guarda el nombre, el nombre científico, el alimento y la edad. Define `comer()`, además de los métodos abstractos `emitirSonido()` y `moverse()`.
- `Canino`: especialización de `Animal` que establece el género `Canis` y proporciona las implementaciones generales de sonido y movimiento.
- `Felino`: especialización de `Animal` que establece el género `Felis` e implementa `Corredor`.
- `Perro`: especialización de `Canino`; representa un perro con sonido propio y capacidad de correr.
- `Gato`: especialización de `Felino`; representa un gato con sonido propio y capacidad de correr.
- `Humano`: especialización de `Animal` que representa a una persona de nombre científico `Homo Sapiens`.
- `Aguila`: especialización de `Animal` que puede volar.
- `Pato`: especialización de `Animal` que puede volar, nadar y correr/caminar.
- `Pez`: especialización de `Animal` que puede nadar.

### Interfaces

El subpaquete `Animales.interfaces` contiene las capacidades/comportamientos que pueden implementar los animales:

- `Corredor`: declara `correr()`.
- `Nadador`: declara `nadar()`.
- `Volador`: declara `volar()`.

Ejemplos de implementación:

- `Perro` y `Gato`: `Corredor`.
- `Aguila`: `Volador`.
- `Pez`: `Nadador`.
- `Pato`: `Volador`, `Nadador` y `Corredor`.
- `Humano`: `Corredor`.
- `Felino`: implementa `Corredor` y es heredada por `Gato`.

### Ejemplo de ejecución

`PruebaAnimales` demuestra la creación de animales, el acceso a sus datos y el polimorfismo. Contiene un arreglo de tipo `Animal` con un `Perro`, un `Aguila` y un `Pez`; al recorrerlo, se invocan las implementaciones específicas de `emitirSonido()` y `moverse()`.

Puede ejecutarse desde el paquete `poo.ejemplos.Animales` como una clase con método `main`.

## Paquete `Figuras`

Contiene clases para modelar figuras geométricas, mostrando el uso de interfaces y clases abstractas.

- Ejemplo de clases: `Figura`, `Circulo`, `Rectangulo`, `Cuadrado`.
- Interfaces: `Dibujable`.
- Implementación de métodos para calcular área y perímetro.

## Paquete `Personales`

Reúne ejemplos adicionales creados para practicar interfaces, herencia, organización por paquetes y pruebas simples. Se divide en varios subpaquetes:

- Subpaquete `interfaces`:
  - Interfaces: `Caminante`, `Trabajador`.

- Subpaquete `usoInterfaces` (ejemplos de uso de interfaces y jerarquía de empleados/personas):
  - Clases base y modelos: `Persona`, `Empleado`, `EmpleadoHora`, `Funcionario`, `Gerente`, `Jefe`, `Vendedor`, `Medicamento`.
  - Clases de prueba: `TestPersona`, `TestEmpleados`, `TestInterfaces`, `TestMedicamento`.

Estos ejemplos muestran cómo:

- Definir y usar interfaces propias (por ejemplo, `Caminante` y `Trabajador`).
- Implementar herencia y polimorfismo entre tipos de empleados y personas.
- Organizar el código en subpaquetes temáticos para mantener la cohesión.
