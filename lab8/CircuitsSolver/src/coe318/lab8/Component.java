package coe318.lab8;

/**
 * Default Component object, that acts as a baseline for Resistor and VoltageSource
 * 
 * @author Kevin L
 */

public class Component {
    private String type;
    private int node1, node2;
    private double value;
    
    /**
     * Constructor for Component, which adds all the parameters into a new object of type Component
     * @param type the name of the component type
     * @param node1 the first node that the component is attached to
     * @param node2 the second node that the component is attached to
     * @param value the value that the component is rated for (resistance or voltage output)
     */
    public Component(String type, int node1, int node2, double value) {
        this.type = type.toUpperCase();
        this.node1 = node1;
        this.node2 = node2;
        this.value = value;
    }

    /**
     * getter for returning node1
     * @return node1
     */
    public int getNode1() {
        return node1;
    }

    /**
     * getter for returning node2
     * @return node2
     */
    public int getNode2() {
        return node2;
    }
    
    /**
     * a modified toString message so that the output matches that in the lab manual
     * @return toString
     */
    @Override
    public String toString() {
        return type + " " + node1 + " " + node2 + " " + value;
    }
    
    
}
