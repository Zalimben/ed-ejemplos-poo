package poo.ejemplos.StarbuzzCoffee.condiment;

import poo.ejemplos.StarbuzzCoffee.Beverage;
import poo.ejemplos.StarbuzzCoffee.CondimentDecorator;

public class Mocha extends CondimentDecorator {

    public Mocha(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String description() {
        return beverage.description() + ", Mocha";
    }

    @Override
    public double cost() {
        if (beverage.size() == Beverage.Size.TALL) {
            return 0.20 + beverage.cost();
        } else if (beverage.size() == Beverage.Size.GRANDE) {
            return 0.25 + beverage.cost();
        }
        return 0.30 + beverage.cost();
    }

}
