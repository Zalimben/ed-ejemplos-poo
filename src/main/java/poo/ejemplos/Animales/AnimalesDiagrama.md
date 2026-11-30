## Diagrama de clases - Animales

```mermaid
classDiagram
direction BT
class Aguila
class Animal
class Corredor {
<<Interface>>
}
class Gato
class Humano
class Nadador {
<<Interface>>
}
class Pato
class Perro
class Pez
class Volador {
<<Interface>>
}
class Canino
class Felino

Aguila  -->  Animal
Aguila  ..>  Volador
Gato  -->  Felino
Humano  -->  Animal
Humano  ..>  Corredor
Pato  -->  Animal
Pato  ..>  Corredor
Pato  ..>  Nadador
Pato  ..>  Volador
Canino  -->  Animal
Canino  ..>  Corredor
Felino  -->  Animal
Felino  ..>  Corredor
Perro  -->  Canino
Pez  -->  Animal
Pez  ..>  Nadador
```
