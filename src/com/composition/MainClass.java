package com.composition;

public class MainClass {
	public static void main(String[] args) {

        MySmartKitchen kitchen = new MySmartKitchen();

        // Step 1: Set initial work flags
        kitchen.setKitchenState(true, true, true);

        // Step 2: Perform work
        kitchen.doKitchenWork();

        // Step 3: Update state again (simulate change)
        kitchen.setKitchenState(false, true, false);

        // Step 4: Perform work again
        kitchen.doKitchenWork();
    }

}
