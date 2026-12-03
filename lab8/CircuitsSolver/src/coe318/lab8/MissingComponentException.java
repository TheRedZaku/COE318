package coe318.lab8;

/**
 * Checks if there are components missing from the list (empty)
 * @author Kevin L
 */
public class MissingComponentException extends RuntimeException {
    
    /**
     * checks if there are no components initialized
     * @param message error message
     */
    public MissingComponentException(String message) {
        super(message);
    }
}
