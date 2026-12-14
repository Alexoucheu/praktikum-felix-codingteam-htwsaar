import java.util.ArrayList;
public class PayTestDrive {
    public static void main(String[] args) {
	    CreditCard creditCard = new CreditCard();
	    PayPal payPal = new PayPal();
	    VirtualCreditCard virtualCreditCard = new VirtualCreditCard();
	    GooglePay googlePay = new GooglePay();
		
		ArrayList<PaymentMethod> myArrayList = new ArrayList<PaymentMethod>();
		myArrayList.add(creditCard);
		myArrayList.add(payPal);
		myArrayList.add(virtualCreditCard);
		myArrayList.add(googlePay);
		
		for (int i = 0; i < myArrayList.size(); i++) {
			System.out.println(myArrayList.get(i).getHolder());
			myArrayList.get(i).processPayment(100.0);
			myArrayList.get(i).refundPayment(25.0);
		}
		
		
	    /* System.out.println(payPal.getHolder());
	    payPal.processPayment(100.0);

	    System.out.println(creditCard.getHolder());
	    creditCard.processPayment(100.0);
	   
	    System.out.println(virtualCreditCard.getHolder());
	    virtualCreditCard.processPayment(100.0);

	    System.out.println(googlePay.getHolder());
	    googlePay.processPayment(100.0); */
    }
}
