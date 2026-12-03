package coe318.lab8;

/**
 * Resistor object that stores the name, nodes, and value, with a modified resistorNumber in the name to track the number of resistors
 * 
 * @author Kevin L
 */
public class Resistor extends Component {
    private final int resistorNumber;
    
    /**
     * Constructs a resistor with the following parameters
     * @param resistance the name of the resistor; Formatted as R[n], for n any index
     * @param node1 the first node of the resistor
     * @param node2 the second node of the resistor; in the case of a resistor, the node order doesn't matter
     * @param ohms the value that the component is rated for (resistance)
     * @param resistorNumber the index value of the resistor
     */
    public Resistor(String resistance, int node1, int node2, double ohms, int resistorNumber) {
        super(resistance.toUpperCase() + resistorNumber, node1, node2, ohms);
        this.resistorNumber = resistorNumber; //tracks the index value
        
    }
    
}
