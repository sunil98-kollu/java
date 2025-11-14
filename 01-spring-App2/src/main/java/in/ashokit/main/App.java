package in.ashokit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.ashokit.bean.Atm;
import in.ashokit.bean.Car;
import in.ashokit.bean.Engine;

public class App {
public static void main(String[] args) {
	//start IOC container
	ApplicationContext cttx=new ClassPathXmlApplicationContext("spring.beans.xml");
	//get the bean object from container 
	//Engine bean=cttx.getBean(Engine.class);
	Atm beans=cttx.getBean(Atm.class);
	// calling bean class method
	//bean.start();
	beans.withdraw();
}
}





















/*
 
 ioc is resp to perform DI 
 one clas obj into another obj called DI
 
 constructor injection 
 setter injection
 field injection
*/