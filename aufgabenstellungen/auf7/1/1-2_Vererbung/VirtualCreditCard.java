public class VirtualCreditCard extends CreditCard {
    public void payWithVirtualCreditCard(double amount) {
        System.out.println( getHolder() + " paid " + amount + " EUR using VirtualCreditCard.");
    }
}
