package test.marvel.base;

public class Person {

	protected String name;
	protected int age;
	private String secretIdentity;
	
	
	
	public String getSecretIdentity() {
		return secretIdentity;
	}

	public void setSecretIdentity(String secretIdentity) {
		this.secretIdentity = secretIdentity;
	}

	public void eat(String food) {
		System.out.println("Person eats "	+ food);
	}
	
	public void sleep() {
		System.out.println("Person sleeps");
	}
	
	public void walk() {
		System.out.println("Person walks");
	}
	
	public void superPower() {
		System.out.println("Super power of person");
	}
	
	
}
