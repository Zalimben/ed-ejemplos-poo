## Diagrama de clases - TheDuckApp

```mermaid
classDiagram
direction TB

class Duck {
  <<abstract>>
  FlyBehavior flyBehavior
  QuackBehavior quackBehavior
  +Duck()
  +setFlyBehavior(FlyBehavior)
  +setQuackBehavior(QuackBehavior)
  +performFly()
  +performQuack()
  +swim()
  +display()
}

class MallardDuck {
  +MallardDuck()
  +display()
}

class ModelDuck {
  +ModelDuck()
  +display()
}

class RedHeadDuck {
  +RedHeadDuck()
  +display()
}

class DecoyDuck {
  +DecoyDuck()
  +display()
}

class RubberDuck {
  +RubberDuck()
  +display()
}

class FlyBehavior {
  <<interface>>
  +fly()
}

class FlyWithWings {
  +fly()
}

class FlyNoWay {
  +fly()
}

class FlyRockeredPowered {
  +fly()
}

class QuackBehavior {
  <<interface>>
  +quack()
}

class Quack {
  +quack()
}

class MuteQuack {
  +quack()
}

class Squeak {
  +quack()
}

Duck <|-- MallardDuck
Duck <|-- ModelDuck
Duck <|-- RedHeadDuck
Duck <|-- DecoyDuck
Duck <|-- RubberDuck

FlyBehavior <|.. FlyWithWings
FlyBehavior <|.. FlyNoWay
FlyBehavior <|.. FlyRockeredPowered
QuackBehavior <|.. Quack
QuackBehavior <|.. MuteQuack
QuackBehavior <|.. Squeak

Duck --> FlyBehavior : delegates flying to
Duck --> QuackBehavior : delegates quacking to

note for MallardDuck "Initial behaviors: FlyWithWings, Quack"
note for ModelDuck "Initial behaviors: FlyNoWay, Quack"
note for RedHeadDuck "Initial behaviors: FlyWithWings, Quack"
note for DecoyDuck "Initial behaviors: FlyNoWay, MuteQuack"
note for RubberDuck "Initial behaviors: FlyNoWay, Squeak"
```
