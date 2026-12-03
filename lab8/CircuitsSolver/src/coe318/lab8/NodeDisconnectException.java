package coe318.lab8;

/**
 * Checks if the nodes do not form a complete loop
 * @author Kevin L
 */
public class NodeDisconnectException extends RuntimeException {
    
    public NodeDisconnectException(String message) {
        super(message);
    }
}
