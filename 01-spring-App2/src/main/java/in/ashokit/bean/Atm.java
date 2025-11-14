package in.ashokit.bean;

public class Atm {
	 private IPrinter printer;
	 
	 public Atm(IPrinter printer) {
	        this.printer = printer;
	        System.out.println("ATM Constructor executed");
	    }

	    public void withdraw() {
	        printer.print("Amount Withdrawn Successfully");
	    }
	    
}
