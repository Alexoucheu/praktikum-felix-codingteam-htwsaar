public class PayTestDrive {
    public static void main(String[] args) {
	   CreditCard creditCard = new CreditCard();
	   PayPal payPal = new PayPal();
	   VirtualCreditCard virtualCreditCard = new VirtualCreditCard();
	   GooglePay googlePay = new GooglePay();


	   System.out.println(payPal.getHolder());
	   payPal.payWithPayPal(100.0);

	   System.out.println(creditCard.getHolder());
	   creditCard.payWithCreditCard(100.0);

	   System.out.println(googlePay.getHolder());
	   googlePay.payWithGooglePay(100.0);
    }
}
