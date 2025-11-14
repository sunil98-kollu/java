package in.ashokit.bean;

public class DebitCardPayment implements IPayment {


	    @Override
	    public boolean pay(String msg) {
		 System.out.println("DebitCardPayment : " );
		 return true;
	    }

}
