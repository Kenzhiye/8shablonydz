package decorator;

public class Tea implements Beverage {

    public String getDescription() {
        return "Tea";
    }

    public double cost() {
        return 1.5;
    }
}