package decorator;

public class Mocha implements Beverage {

    public String getDescription() {
        return "Mocha";
    }

    public double cost() {
        return 3.0;
    }
}