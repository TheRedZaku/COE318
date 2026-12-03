package coe318.lab8;

/**
 * Checks if there are components missing from the list (empty)
 * @author Kevin L
 */
public class MissingComponentException extends RuntimeException {
    public MissingComponentException(String message) {
        super(message);
    }
}
