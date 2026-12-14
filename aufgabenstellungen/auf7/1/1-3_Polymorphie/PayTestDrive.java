public class PayTestDrive {
    public static void main(String[] args) {
	   CreditCard creditCard = new CreditCard();
	   PayPal payPal = new PayPal();
	   VirtualCreditCard virtualCreditCard = new VirtualCreditCard();
	   GooglePay googlePay = new GooglePay();


	   System.out.println(payPal.getHolder());
	   payPal.processPayment(100.0);

	   System.out.println(creditCard.getHolder());
	   creditCard.processPayment(100.0);
	   
	   System.out.println(virtualCreditCard.getHolder());
	   virtualCreditCard.processPayment(100.0);

	   System.out.println(googlePay.getHolder());
	   googlePay.processPayment(100.0);
    }
}
