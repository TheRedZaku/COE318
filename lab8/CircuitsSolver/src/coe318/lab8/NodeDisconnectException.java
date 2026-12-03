package coe318.lab8;

/**
 * Checks if the nodes do not form a complete loop
 * @author Kevin L
 */
public class NodeDisconnectException extends RuntimeException {
    
    /**
     * checks if the nodes form a disconnection (do not include 0 to n-1)
     * @param message error message
     */
    public NodeDisconnectException(String message) {
        super(message);
    }
}
