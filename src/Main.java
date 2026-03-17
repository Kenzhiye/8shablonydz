public class Main {

    public static void main(String[] args) {

        System.out.println("DECORATOR");

        Beverage drink = new Espresso();
        drink = new Milk(drink);
        drink = new Sugar(drink);
        drink = new WhippedCream(drink);

        System.out.println("Order: " + drink.getDescription());
        System.out.println("Total cost: $" + drink.cost());


        System.out.println("\nADAPTER");

        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(100);

        StripePaymentService stripe = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripe);
        stripeAdapter.processPayment(200);

        CryptoPaymentService crypto = new CryptoPaymentService();
        IPaymentProcessor cryptoAdapter = new CryptoPaymentAdapter(crypto);
        cryptoAdapter.processPayment(300);
    }
}


/* DECORATOR */

interface Beverage {

    String getDescription();
    double cost();

}


class Espresso implements Beverage {

    public String getDescription() {
        return "Espresso";
    }

    public double cost() {
        return 2.0;
    }
}


class Latte implements Beverage {

    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 2.5;
    }
}


class Mocha implements Beverage {

    public String getDescription() {
        return "Mocha";
    }

    public double cost() {
        return 3.0;
    }
}


abstract class BeverageDecorator implements Beverage {

    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

}


class Milk extends BeverageDecorator {

    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    public double cost() {
        return beverage.cost() + 0.5;
    }
}


class Sugar extends BeverageDecorator {

    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    public double cost() {
        return beverage.cost() + 0.2;
    }
}


class WhippedCream extends BeverageDecorator {

    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    public double cost() {
        return beverage.cost() + 0.7;
    }
}



/* ADAPTER */

interface IPaymentProcessor {

    void processPayment(double amount);

}


class PayPalPaymentProcessor implements IPaymentProcessor {

    public void processPayment(double amount) {

        System.out.println("PayPal payment: $" + amount);

    }
}


class StripePaymentService {

    public void makeTransaction(double totalAmount) {

        System.out.println("Stripe payment: $" + totalAmount);

    }
}


class StripePaymentAdapter implements IPaymentProcessor {

    private StripePaymentService stripe;

    public StripePaymentAdapter(StripePaymentService stripe) {
        this.stripe = stripe;
    }

    public void processPayment(double amount) {

        stripe.makeTransaction(amount);

    }
}


class CryptoPaymentService {

    public void sendCrypto(double amount) {

        System.out.println("Crypto payment: $" + amount);

    }
}


class CryptoPaymentAdapter implements IPaymentProcessor {

    private CryptoPaymentService crypto;

    public CryptoPaymentAdapter(CryptoPaymentService crypto) {
        this.crypto = crypto;
    }

    public void processPayment(double amount) {

        crypto.sendCrypto(amount);

    }
}