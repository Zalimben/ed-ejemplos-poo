package poo.ejemplos.StarbuzzCoffee;

import poo.ejemplos.StarbuzzCoffee.Beverage.Size;
import poo.ejemplos.StarbuzzCoffee.beverage.Espresso;
import poo.ejemplos.StarbuzzCoffee.condiment.Mocha;
import poo.ejemplos.StarbuzzCoffee.condiment.Whip;

public class StarbuzzCoffee {

    public static void main(String[] args) {

        System.out.println("\nWelcome to Starbuzz Coffee!");

        Beverage beverage = new Espresso();
        System.out.println(beverage.description() + " $" + roundToTwoDecimals(beverage.cost()));

        beverage = new Espresso(Size.VENTI);
        System.out.println(beverage.description() + " $" + roundToTwoDecimals(beverage.cost()));

        beverage = new Mocha(beverage);
        System.out.println(beverage.description() + " $" + roundToTwoDecimals(beverage.cost()));

        beverage = new Whip(beverage);
        System.out.println(beverage.description() + " $" + roundToTwoDecimals(beverage.cost()));

    }

    private static double roundToTwoDecimals(double cost) {
        // This method is intended to round the cost to two decimal places.
        // Implementation can be added here if needed.
        return Math.round(cost * 100.0) / 100.0;
    }

}
