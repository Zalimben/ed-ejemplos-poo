package poo.ejemplos.TheDuckApp.ducks;

import poo.ejemplos.TheDuckApp.fly.FlyWithWings;
import poo.ejemplos.TheDuckApp.quack.Quack;

public class MallardDuck extends Duck {

    public MallardDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("I'm a real Mallard duck");
    }

}
