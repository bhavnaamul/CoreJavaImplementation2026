package test.marvel.app;

import test.marvel.base.Person;
import test.marvel.heroes.CaptainAmerica;
import test.marvel.heroes.IronMan;
import test.marvel.heroes.SpiderMan;

public class UpcastingDemo {
	
		public static void main(String[] args) {
			
			Person spidy=new Person();
			spidy.setSecretIdentity("Peter Parker");
			System.out.println("Person's secret identity is: " + spidy.getSecretIdentity());
			
			//Upcasting
			spidy = new SpiderMan();
			spidy.eat("Food");
			spidy.sleep();
		//	spidy.usePower(); // This will give a compile-time error because the reference type is Person,
			                  //which does not have the usePower() method.
			
			spidy.superPower();
			
			
			Person p1= new Person();
			p1.setSecretIdentity("Bruce Wayne");
			ParentUtility.printName(p1);
			p1 = new SpiderMan();
			p1.setSecretIdentity("Peter Parker");
			ParentUtility.printName(p1);
			
			
			CaptainAmerica ca = new CaptainAmerica();
			ca.setSecretIdentity("Steve Rogers");
			ParentUtility.printName(ca);
			
			IronMan ironman= new IronMan();
			ironman.setSecretIdentity("Tony Stark");
			ParentUtility.printName(ironman);
			
			
			
			
			
		}

}
