public class CreditCard extends PaymentMethod{
    @Override public void processPayment(double amount) {
        System.out.println( getHolder() + " paid " + amount + " EUR by credit card.");
    }
}
