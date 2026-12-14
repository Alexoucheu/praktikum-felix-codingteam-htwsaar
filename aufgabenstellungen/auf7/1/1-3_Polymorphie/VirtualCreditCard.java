public class VirtualCreditCard extends CreditCard {
    @Override public void processPayment(double amount) {
        System.out.println( getHolder() + " paid " + amount + " EUR using Virtual Credit Card.");
    }
	
	@Override public void refundPayment(double amount) {
		System.out.println(getHolder() + " recieved a refund of " + amount + " EUR by Virtual Credit Card.");
	}
}
