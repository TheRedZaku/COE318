package coe318.lab8;

/**
 *
 * @author Kevin L
 */

public class Component {
    private String type;
    private int node1, node2;
    private double value;
    
    public Component(String type, int node1, int node2, double value) {
        this.type = type.toUpperCase();
        this.node1 = node1;
        this.node2 = node2;
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public int getNode1() {
        return node1;
    }

    public int getNode2() {
        return node2;
    }

    public double getValue() {
        return value;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setNode1(int node1) {
        this.node1 = node1;
    }

    public void setNode2(int node2) {
        this.node2 = node2;
    }

    public void setValue(double value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return type + " " + node1 + " " + node2 + " " + value;
    }
    
    
}
