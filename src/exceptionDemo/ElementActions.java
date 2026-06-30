package exceptionDemo;

import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

public class ElementActions {
	
	public void click(String locator) throws TimeoutException {

        try {

           System.out.println("Clicked element: " + locator);

        } catch (NoSuchElementException e) {

            throw new ElementNotFoundException(
                    "Element not found: "
                            + locator,
                    e);
        }

	}
}
