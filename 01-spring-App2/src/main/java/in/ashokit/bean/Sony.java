package in.ashokit.bean;

public  class Sony implements IPrinter {


	 @Override
	 public void print(String msg) {
		 System.out.println("Sony Printer: " + msg);
	 }

}
