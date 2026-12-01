package poo.ejemplos.TheDuckApp.ducks;

import poo.ejemplos.TheDuckApp.fly.FlyNoWay;
import poo.ejemplos.TheDuckApp.quack.Squeak;

public class RubberDuck extends Duck {

    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Squeak();
    }

    @Override
    public void display() {
        System.out.println("I'm a rubber duck");
    }

}
