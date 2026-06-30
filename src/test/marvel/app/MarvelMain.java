package test.marvel.app;

import test.marvel.heroes.IronMan;

public class MarvelMain {

	public static void main(String[] args) {
	
		IronMan ironman=new IronMan();
		ironman.walk();
		ironman.eat("Pizza");
		ironman.sleep();
		ironman.usePower();
		ironman.accessFields();

	}

}
