package poo.ejemplos.TheDuckApp.ducks;

import poo.ejemplos.TheDuckApp.fly.FlyNoWay;
import poo.ejemplos.TheDuckApp.quack.Quack;

public class ModelDuck extends Duck {

    public ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("I'm a model duck");
    }
}
