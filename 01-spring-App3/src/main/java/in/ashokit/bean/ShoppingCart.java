package in.ashokit.bean;

public class ShoppingCart {
 private IPayment iPayment;
	 
      public ShoppingCart() {
          this.iPayment = iPayment;
          System.out.println("Payment Constructor 0 param  executed");
          }
	 public ShoppingCart(IPayment iPayment) {
	        this.iPayment = iPayment;
	        System.out.println("Payment Constructor 1 param executed");
	        }
     public void setIPayment(IPayment iPayment) {
	        this.iPayment = iPayment;
            }
		public void checkout() {
//			iPayment.pay("checkout  Successfully");
			 boolean status = iPayment.pay(" Successfully");
		        if(status) {
		            System.out.println("Checkout Successfully");
		        }
		}
}
