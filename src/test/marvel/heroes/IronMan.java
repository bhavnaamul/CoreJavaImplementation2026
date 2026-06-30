package test.marvel.heroes;

import test.marvel.base.Person;

public class IronMan extends Person {
	
	public void usePower() {
		System.out.println("IronMan uses his power of Nano technology and sharp Mind!!");
	}
	
	 public void accessFields() {
		this.name="Tony Stark";
		this.age=45;
		
		System.out.println("Name: " + this.name);
		System.out.println("Age: " + this.age);
	}
	 
	 public void superPower() {
		 System.out.println("Super power of IronMan is his suit");
	 }

}
