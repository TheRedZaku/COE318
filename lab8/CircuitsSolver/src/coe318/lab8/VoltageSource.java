package coe318.lab8;

/**
 *
 * @author Kevin L
 */
public class VoltageSource extends Component {
    private final int sourceNumber;
    
    public VoltageSource(String source, int node1, int node2, double voltage, int sourceNumber) {
        super(source.toUpperCase() + sourceNumber, node1, node2, voltage);
        this.sourceNumber = sourceNumber; // tracks the index value
        
    }

    public int getSourceNumber() {
        return sourceNumber;
    }
    
    
    
}
