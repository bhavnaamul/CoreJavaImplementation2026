package com.composition;

public class MySmartKitchen {
	private MyCoffeeMaker coffeeMaker;
    private MyRefrigerator refrigerator;
    private MyDishWasher dishWasher;

    public MySmartKitchen() {
        this.coffeeMaker = new MyCoffeeMaker();
        this.refrigerator = new MyRefrigerator();
        this.dishWasher = new MyDishWasher();
    }

    public void setKitchenState(boolean coffeeFlag, boolean fridgeFlag, boolean dishWasherFlag) {
        coffeeMaker.setHasWorkToDo(coffeeFlag);
        refrigerator.setHasWorkToDo(fridgeFlag);
        dishWasher.setHasWorkToDo(dishWasherFlag);
    }

    public void doKitchenWork() {
        coffeeMaker.brewCoffee();
        refrigerator.orderFood();
        dishWasher.doDishes();
    }


}
