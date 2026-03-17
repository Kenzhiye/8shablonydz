package adapter;

public class PaymentTest {

    public static void main(String[] args) {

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