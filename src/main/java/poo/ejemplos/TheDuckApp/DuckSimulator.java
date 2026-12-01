package poo.ejemplos.TheDuckApp;

import poo.ejemplos.TheDuckApp.ducks.DecoyDuck;
import poo.ejemplos.TheDuckApp.ducks.Duck;
import poo.ejemplos.TheDuckApp.ducks.MallardDuck;
import poo.ejemplos.TheDuckApp.ducks.ModelDuck;
import poo.ejemplos.TheDuckApp.ducks.RedHeadDuck;
import poo.ejemplos.TheDuckApp.ducks.RubberDuck;
import poo.ejemplos.TheDuckApp.ducks.WoodDuck;
import poo.ejemplos.TheDuckApp.fly.FlyRockeredPowered;
import poo.ejemplos.TheDuckApp.fly.FlyWithWings;
import poo.ejemplos.TheDuckApp.quack.Quack;

public class DuckSimulator {

    static void main(String[] args) {

        System.out.println("The Duck Simulator");
        System.out.print("--------------------------------\n");

        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        System.out.print("--------------------------------\n");

        Duck model = new ModelDuck();
        model.display();
        model.performFly();
        model.setFlyBehavior(new FlyRockeredPowered());
        model.performFly();

        System.out.print("--------------------------------\n");
        model = new DecoyDuck();
        model.display();
        model.performFly();
        model.performQuack();

        System.out.print("--------------------------------\n");
        model = new RedHeadDuck();
        model.display();
        model.performFly();
        model.performQuack();

        System.out.print("--------------------------------\n");
        model = new RubberDuck();
        model.display();
        model.performFly();
        model.performQuack();

        System.out.print("--------------------------------\n");
        model = new WoodDuck();
        model.display();
        model.setFlyBehavior(new FlyWithWings());
        model.performFly();
        model.setQuackBehavior(new Quack());
        model.performQuack();

    }

}
