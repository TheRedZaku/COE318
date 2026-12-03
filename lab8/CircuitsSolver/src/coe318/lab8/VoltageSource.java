package coe318.lab8;

/**
 * VoltageSource object that stores the name, nodes, and value, with a modified sourceNumber in the name to track the number of sources
 * 
 * @author Kevin L
 */
public class VoltageSource extends Component {
    private final int sourceNumber;
    
    public VoltageSource(String source, int node1, int node2, double voltage, int sourceNumber) {
        super(source.toUpperCase() + sourceNumber, node1, node2, voltage);
        this.sourceNumber = sourceNumber; // tracks the index value
        
    }
    
}
