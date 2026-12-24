package poo.ejemplos.StarbuzzCoffee.beverage;

import poo.ejemplos.StarbuzzCoffee.Beverage;

public class HouseBlend extends Beverage {

    public static final double COST = 0.89;

    public HouseBlend() {
        this.description = "House Blend Coffee";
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
