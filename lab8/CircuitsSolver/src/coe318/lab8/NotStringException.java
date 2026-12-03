package coe318.lab8;

/**
 * Checks if the input for the type (resistor or source) is correct, or an entirely different output, in which case it throws an error
 * @author Kevin L
 */
public class NotStringException extends RuntimeException {

    public NotStringException(String message) {
        super(message);
    }
}
