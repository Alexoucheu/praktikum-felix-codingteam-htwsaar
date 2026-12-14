public class PayPal extends PaymentMethod {
    public void payWithPayPal(double amount) {
        System.out.println( getHolder() + " paid " + amount + " EUR using PayPal.");
    }
}
