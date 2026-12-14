public class GooglePay extends PaymentMethod {
    public void payWithGooglePay(double amount) {
        System.out.println( getHolder() + " paid " + amount + " EUR using GooglePay");
    }
}
