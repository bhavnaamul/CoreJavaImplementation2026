package com.compositionDemo;

public class Beak {
	
	private Tongue tongue;
	
	public Beak(Tongue tongue) {
		this.tongue = tongue;
	}

	public Tongue getTongue() {
		return tongue;
	}
	

}
