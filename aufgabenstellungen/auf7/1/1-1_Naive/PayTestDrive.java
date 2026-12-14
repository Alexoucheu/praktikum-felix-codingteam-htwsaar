public class PayTestDrive {
    public static void main(String[] args) {
	   CreditCard myCreditCard = new CreditCard();
	   PayPal myPayPal = new PayPal();

	   myPayPal.payWithPayPal(100.0);
	   myCreditCard.payWithCreditCard(100.0);
    }
}
