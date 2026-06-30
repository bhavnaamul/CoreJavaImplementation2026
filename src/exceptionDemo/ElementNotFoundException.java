package exceptionDemo;

public class ElementNotFoundException  extends FrameworkException {

    public ElementNotFoundException(String message,
                                    Throwable cause) {

        super(message, cause);
    }
}