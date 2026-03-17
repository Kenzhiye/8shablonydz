package decorator;

public class Latte implements Beverage {

    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 2.5;
    }
}