package coe318.lab8;

/**
 *
 * @author Kevin L
 */
public class Resistor extends Component {
    private final int resistorNumber;
    
    public Resistor(String resistance, int node1, int node2, double ohms, int resistorNumber) {
        super(resistance.toUpperCase() + resistorNumber, node1, node2, ohms);
        this.resistorNumber = resistorNumber; //tracks the index value
        
    }
    
    
    
    
    
}
