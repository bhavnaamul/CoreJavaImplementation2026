package abstarctionInheritancePolymorphismdemo;

public class Demotest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vehicle car = new Car();
		car.start();
		car.stop();
		car.accelerate();
		
		Vehicle bus = new Bus();
		bus.start();
		bus.stop();
		bus.accelerate();
	}

}
