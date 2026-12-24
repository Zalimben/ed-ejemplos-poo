package poo.ejemplos.StarbuzzCoffee.condiment;

import poo.ejemplos.StarbuzzCoffee.Beverage;
import poo.ejemplos.StarbuzzCoffee.CondimentDecorator;

public class Milk extends CondimentDecorator {

    public Milk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String description() {
        return beverage.description() + ", Milk";
    }

    @Override
    public double cost() {
        if (beverage.size() == Beverage.Size.TALL) {
            return 0.05 + beverage.cost();
        } else if (beverage.size() == Beverage.Size.GRANDE) {
            return 0.07 + beverage.cost();
        }

        return 0.10 + beverage.cost();
    }

}
