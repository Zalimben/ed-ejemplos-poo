# Proyecto de Ejemplos POO

Este proyecto contiene ejemplos de Programación Orientada a Objetos (POO) en Java, organizados en
tres paquetes principales:

## Paquete `Animales`

Incluye clases que representan diferentes tipos de animales, demostrando conceptos como herencia,
polimorfismo y encapsulamiento.

- Clases: `Animal` (clase abstracta), `Canino`, `Felino`, `Perro`, `Gato`, `Humano`, `Aguila`, `Pato`, `Pez`.
- Subpaquete `interfaces`:
  - Interfaces: `Corredor`, `Nadador`, `Volador`.
- Clase de prueba: `PruebaAnimales`.

## Paquete `Figuras`

Contiene clases para modelar figuras geométricas, mostrando el uso de interfaces y clases
abstractas.

- Ejemplo de clases: `Figura`, `Circulo`, `Rectangulo`, `Cuadrado`, `Fractal`.
- Interfaces: `Dibujable`.
- Implementación de métodos para calcular área y perímetro.

## Paquete `Personales`

Reúne ejemplos adicionales creados para practicar interfaces, herencia, organización por paquetes
y pruebas simples. Se divide en varios subpaquetes:

- Subpaquete `interfaces`:
  - Interfaces: `Caminante`, `Trabajador`.

- Subpaquete `usoInterfaces` (ejemplos de uso de interfaces y jerarquía de empleados/personas):
  - Clases base y modelos: `Persona`, `Empleado`, `EmpleadoHora`, `Funcionario`, `Gerente`, `Jefe`, `Vendedor`, `Medicamento`.
  - Clases de prueba: `TestPersona`, `TestEmpleados`, `TestInterfaces`, `TestMedicamento`.

Estos ejemplos muestran cómo:
- Definir y usar interfaces propias (p. ej., `Caminante`, `Trabajador`).
- Implementar herencia y polimorfismo entre tipos de empleados y personas.
- Organizar el código en subpaquetes temáticos para mantener la cohesión.
