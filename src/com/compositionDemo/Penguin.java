package com.compositionDemo;

public class Penguin extends Bird {
	
	private Beak beak;
	
	public Penguin(String name, int age, Beak beak) {
		super(name, age);
		this.beak = beak;
	}

	public Beak getBeak() {
		return beak;
	}
	
	public void swim() {
		System.out.println(getName() + " is swimming.");
	}

}
