package poo.ejemplos.StarbuzzCoffee.beverage;

import poo.ejemplos.StarbuzzCoffee.Beverage;

public class Espresso extends Beverage {

    public static final double COST = 1.99;

    public Espresso() {
        this.description = "Espresso Coffee";
    }

    public Espresso(Size size) {
        this.description = "Espresso Coffee";
        this.size = size;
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
