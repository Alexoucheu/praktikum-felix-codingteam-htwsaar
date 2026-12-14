public class PayPal extends PaymentMethod {
    @Override public void processPayment(double amount) {
		System.out.println( getHolder() + " paid " + amount + " EUR using PayPal.");
	}
	
	@Override public void refundPayment(double amount) {
		System.out.println(getHolder() + " recieved a refund of " + amount + " EUR by PayPal.");
	}
}
