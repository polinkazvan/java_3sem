package exception;

public class CompositionException extends Exception {

    public CompositionException(String message) {
        super(message);
    }
    public CompositionException(String message, Throwable cause) {
        super(message, cause);
    }
}