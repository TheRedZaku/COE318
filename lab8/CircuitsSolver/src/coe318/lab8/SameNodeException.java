package coe318.lab8;

/**
 * Checks if the nodes for an Component object start and end at the same spot, in which case it throws an error
 * @author Kevin L
 */
public class SameNodeException extends RuntimeException{
    
    public SameNodeException(String message) {
        super(message);
    }
}
