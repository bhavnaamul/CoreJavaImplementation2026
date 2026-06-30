package polymorphism;

public class DemoPolymporphsim {
	
	public void add(int a, int b) {
		System.out.println("Sum of 2 numbers: " + (a+b));
	}
	
	public void add(int a, int b, int c) {
		System.out.println("Sum of 3 numbers: " + (a+b+c));
	}
	
	public void add(double a, double b) {
		System.out.println("Sum of 2 double numbers: " + (a+b));
	}
	
	public void add(String a, String b) {
		System.out.println("Concatenation of 2 strings: " + (a+b));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		DemoPolymporphsim demo = new DemoPolymporphsim();
//		demo.add(10, 20);
//		demo.add(10, 20, 30);
//		demo.add(10.5, 20.5);
//		demo.add("Hello ", "World!");

		
		Animal animal = new Dog();
		animal.sound();
		
		Animal animal2 = new Cat();
		animal2.sound();
	}

}
