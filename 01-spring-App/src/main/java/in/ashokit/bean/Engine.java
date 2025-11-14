package in.ashokit.bean;

public class Engine {

	public Engine() {
		System.out.println("engine::constructor executed");
	}
	public  boolean start() {
		System.out.println("engine::strating");
		return true;
		
	}
	
}
//ioc dont know class , need to manage class ip to ioc to manage class