package coe318.lab8;

/**
 * Checks if the nodes for an Component object start and end at the same spot, in which case it throws an error
 * @author Kevin L
 */
public class SameNodeException extends RuntimeException{
    
    /**
     * checks if the nodes on a component start and end at the same point
     * @param message error message
     */
    public SameNodeException(String message) {
        super(message);
    }
}
