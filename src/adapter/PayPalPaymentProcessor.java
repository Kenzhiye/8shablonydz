package adapter;

public class PayPalPaymentProcessor implements IPaymentProcessor {

    public void processPayment(double amount) {

        System.out.println("PayPal payment: $" + amount);

    }
}