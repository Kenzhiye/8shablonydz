package decorator;

public class CoffeeTest {

    public static void main(String[] args) {

        Beverage drink = new Espresso();

        drink = new Milk(drink);
        drink = new Sugar(drink);
        drink = new WhippedCream(drink);

        System.out.println("Order: " + drink.getDescription());
        System.out.println("Total price: $" + drink.cost());
    }
}