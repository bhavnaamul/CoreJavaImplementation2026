package com.compositionDemo;

public class TestBird {
	
	public static void main(String args[])	{
		Tongue tongue = new Tongue("Long Tongue");
	    Beak beak = new Beak(tongue);
	    Penguin bird = new Penguin("Pingu", 5, beak);
	    bird.swim();
	    
		System.out.println("Bird Name: " + bird.getName());
		System.out.println("Bird Age: " + bird.getAge());
		System.out.println("Beak's Tongue Name: " + beak.getTongue().getName());
	}

}
