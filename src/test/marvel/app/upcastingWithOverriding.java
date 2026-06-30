package test.marvel.app;

import test.marvel.base.Person;
import test.marvel.heroes.SpiderMan;

public class upcastingWithOverriding {
	
	public static void main(String[] args) {
	
	Person spidy=new Person();
	//Upcasting
	spidy = new SpiderMan();
	spidy.eat("Food");
	spidy.sleep();
//	spidy.usePower(); // This will give a compile-time error because the reference type is Person,
	                  //which does not have the usePower() method.
	
	spidy.superPower();

}
}
