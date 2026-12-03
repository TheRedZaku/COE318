package coe318.lab8;

/**
 * VoltageSource object that stores the name, nodes, and value, with a modified sourceNumber in the name to track the number of sources
 * 
 * @author Kevin L
 */
public class VoltageSource extends Component {
    private final int sourceNumber;
    
    /**
     * Constructs a voltage source with the following parameters
     * @param source the voltage source name
     * @param node1 the first node that the component is attached to
     * @param node2 the second node that the component is attached to
     * @param voltage the value that the component is rated for (voltage output)
     * @param sourceNumber the index value of the source
     */
    public VoltageSource(String source, int node1, int node2, double voltage, int sourceNumber) {
        super(source.toUpperCase() + sourceNumber, node1, node2, voltage);
        this.sourceNumber = sourceNumber; // tracks the index value
        
    }
    
}
