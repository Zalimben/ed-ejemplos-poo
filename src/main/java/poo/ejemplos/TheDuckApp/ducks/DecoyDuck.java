package poo.ejemplos.TheDuckApp.ducks;

import poo.ejemplos.TheDuckApp.fly.FlyNoWay;
import poo.ejemplos.TheDuckApp.quack.MuteQuack;

public class DecoyDuck extends Duck {

    public DecoyDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new MuteQuack();
    }

    @Override
    public void display() {
        System.out.println("I'm a decoy duck!");
    }

}
