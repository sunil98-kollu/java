package in.ashokit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.ashokit.bean.ShoppingCart;

public class App {
public static void main(String[] args) {
	//start IOC container
	ApplicationContext cttx=new ClassPathXmlApplicationContext("spring.beans.xml");
	//get the bean object from container 
	ShoppingCart beans=cttx.getBean(ShoppingCart.class);
	// calling bean class method
	beans.checkout();
}
}





















/*
 
 ioc is resp to perform DI 
 one clas obj into another obj called DI
 
 constructor injection 
 setter injection
 field injection
*/