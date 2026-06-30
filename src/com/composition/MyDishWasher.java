package com.composition;

public class MyDishWasher {
	 private boolean hasWorkToDo;

	    public void setHasWorkToDo(boolean hasWorkToDo) {
	        this.hasWorkToDo = hasWorkToDo;
	    }

	    public void doDishes() {
	        if (hasWorkToDo) {
	            System.out.println("Washing dishes...");
	            hasWorkToDo = false;
	        }
	    }
	}