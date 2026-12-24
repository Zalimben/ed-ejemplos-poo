package poo.ejemplos.StarbuzzCoffee;

public abstract class Beverage {

    public static final double GRANDE_COST = 0.15;
    public static final double VENTI_COST = 0.20;

    public enum Size {
        TALL,
        GRANDE,
        VENTI;

        public double cost() {
            return switch (this) {
                case GRANDE -> GRANDE_COST;
                case VENTI -> VENTI_COST;
                default -> 0.0;
            };
        }

    }

    protected String description = "Unknown Beverage";

    protected Size size = Size.TALL;

    public String description() {
        return size.name() + " " + description;
    }

    public abstract double cost();

    public Size size() {
        return size;
    }

    public void size(Size size) {
        this.size = size;
    }

}