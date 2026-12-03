
package coe318.lab8;

/**
 * Exception for when the input is a negative node
 * @author Kevin L
 */
public class NegativeInputException extends RuntimeException {
    /**
     * reuses RuntimeException to output a message (custom) about the user using negative nodes
     * @param errorMessage the message that will come out when the node input is negative
     */
    public NegativeInputException (String errorMessage) {
        super(errorMessage);
    }
}
