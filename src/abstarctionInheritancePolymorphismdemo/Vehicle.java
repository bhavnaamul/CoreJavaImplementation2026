package abstarctionInheritancePolymorphismdemo;

public interface Vehicle {
	//abstraction defines what operations must exist but not how they will be implemented
	//in interface all methods are abstract by default so we don't need to specify the abstract keyword
	//in interface all variables are public static final by default so we don't need to specify those keywords
	//interface can only have abstract methods and final variables
	//interface cannot be instantiated but can be implemented by classe
    //interface can be implemented by multiple classes and a class can implement multiple interfaces
	//interface is used to achieve abstraction and multiple inheritance in java
	//interface is used to define a contract that must be followed by the implementing classes
	//interface is used to achieve loose coupling between the classes
	//interface is used to achieve polymorphism in java
	//interface can have default and static methods with implementation but those are not abstract methods
	//interface cannot have constructors because it cannot be instantiated
	//interface can have nested types like classes, interfaces, enums but those are not commonly used
	//interface is used to achieve abstraction and multiple inheritance in java
	
	abstract void start();
	abstract void stop();
	abstract void accelerate();	

}
