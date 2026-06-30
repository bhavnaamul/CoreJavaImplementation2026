package abstarctionInheritancePolymorphismdemo;

public class Car implements Vehicle {
	//Allows child classes:	to reuse parent structure.
	//Car inherits:Vehicle properties,Vehicle behavior contracts.
	public void start() {
		System.out.println("Car is starting");
	}
	
	public void stop() {
		System.out.println("Car is stopping");
	}

	@Override
	public void accelerate() {
		// TODO Auto-generated method stub
		System.out.println("Car is accelerating");
		
	}

}
