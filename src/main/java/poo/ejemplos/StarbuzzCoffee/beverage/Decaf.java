package poo.ejemplos.StarbuzzCoffee.beverage;

import poo.ejemplos.StarbuzzCoffee.Beverage;

public class Decaf extends Beverage {

    public static final double COST = 1.05;

    public Decaf() {
        this.description = "Decaf Coffee";
    }

    @Override
    public double cost() {
        if (size() == Size.GRANDE) {
            return COST + size().cost();
        } else if (size() == Size.VENTI) {
            return COST + size().cost();
        }
        return COST + size().cost();
    }

}
