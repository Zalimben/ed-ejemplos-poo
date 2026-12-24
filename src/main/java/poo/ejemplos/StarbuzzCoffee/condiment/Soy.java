package poo.ejemplos.StarbuzzCoffee.condiment;

import poo.ejemplos.StarbuzzCoffee.Beverage;
import poo.ejemplos.StarbuzzCoffee.CondimentDecorator;

public class Soy extends CondimentDecorator {

    public Soy(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String description() {
        return beverage.description() + ", Soy";
    }

    @Override
    public double cost() {
        if (beverage.size() == Beverage.Size.TALL) {
            return 0.10 + beverage.cost();
        } else if (beverage.size() == Beverage.Size.GRANDE) {
            return 0.15 + beverage.cost();
        }
        return 0.20 + beverage.cost();
    }

}
