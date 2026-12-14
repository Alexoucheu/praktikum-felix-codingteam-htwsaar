public class VirtualCreditCard extends CreditCard {
    @Override public void processPayment(double amount) {
        System.out.println( getHolder() + " paid " + amount + " EUR using VirtualCreditCard.");
    }
}
