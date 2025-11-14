package in.ashokit.bean;

public class Car {
  private Engine eng=null;
	public Car() {
		System.out.println("car constructor:0 param");
	}
	
	public Car(Engine eng) {
		this.eng=eng;
		System.out.println("car constructor:1 param");
	}
	
   public void setEng(Engine eng) {
	   this.eng=eng;
	   System.out.println("setEngine: executed");
   }
	public void  drive() {
		boolean start=eng.start();
				if(start) {
					System.out.println("car starting");
				}
				else {
					System.out.println("engine fault");
				}
	}
}
