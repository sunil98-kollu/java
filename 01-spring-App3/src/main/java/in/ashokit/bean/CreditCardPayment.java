package in.ashokit.bean;

public class CreditCardPayment  implements IPayment{

	 @Override
	    public boolean pay(String msg) {
		 System.out.println("CreditCardPayment calling: " );
		 return true;
	    }
}
