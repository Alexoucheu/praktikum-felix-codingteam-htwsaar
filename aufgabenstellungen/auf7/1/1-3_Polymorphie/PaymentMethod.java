public class PaymentMethod {
    String holder = "Fritz";

    public String getHolder() {
        return holder;
    }
	
	public void processPayment(double amount) {
		System.out.println(getHolder() + " paid " + amount + " EUR.");
	}
	
	public void refundPayment(double amount) {
		System.out.println(getHolder() + " recieved a refund of " + amount + " EUR.");
	}
}
