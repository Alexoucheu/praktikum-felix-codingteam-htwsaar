public class CreditCard extends PaymentMethod{
    @Override public void processPayment(double amount) {
        System.out.println( getHolder() + " paid " + amount + " EUR by Credit Card.");
    }
	
	@Override public void refundPayment(double amount) {
		System.out.println(getHolder() + " recieved a refund of " + amount + " EUR by Credit Card.");
	}
}
