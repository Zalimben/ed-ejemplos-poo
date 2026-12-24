package poo.ejemplos.StarbuzzCoffee.beverage;

import poo.ejemplos.StarbuzzCoffee.Beverage;

public class DarkRoast extends Beverage {

    public static final double COST = 0.99;

    public DarkRoast() {
        this.description = "Dark Roast Coffee";
    }

    @Override
    public double cost() {
        if (size() == Size.GRANDE) {
            return COST + size().cost();
        } else if (size() == Size.VENTI) {
            return COST + size().cost();
        }
        return Math.round(COST + size().cost());
    }

}