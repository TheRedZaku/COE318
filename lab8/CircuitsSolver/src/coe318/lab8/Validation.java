package coe318.lab8;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Kevin L
 */
public class Validation {
    
    public boolean isValid(String test, Scanner scanner) {
        if (test.equalsIgnoreCase("r") || test.equalsIgnoreCase("v")) {
            return true; //this is a valid input.
        } else {
            //scanner.skip("\n");
            scanner.nextLine();
            throw new NotStringException("This is not a resistor or a voltage source. Please try again.");
        }
            
        //return false;       
    }
    
    public int isEndOrSpiceOrContinue(String test, ArrayList<Component> componentList) {
        if (test.equalsIgnoreCase("end")) {
            return 1; //1 is to end the program
        } else if (test.equalsIgnoreCase("spice")) {
            allNodesConnected(componentList);
            return -1; //-1 is spice
        } else {
            return 0; //0 is for continuing
        }
    }
    
   public void areNodesIdentical(int node1, int node2) {
       if (node1 == node2) {
           throw new SameNodeException("The component cannot start and end at the same node. Please try again.");
       }
   }
   
   public void allNodesConnected(ArrayList<Component> componentList) {
       //max is just the arrayIndex size
       
       int MAX = -1, node1 = 0, node2 = 0;
       
       
       for (Component c : componentList) {
           if (c.getNode1() > MAX) {
               MAX = c.getNode1();
           }
           if (c.getNode2() > MAX) {
               MAX = c.getNode2();
           }
           //sets the max node value
           
       }
       
       boolean[] connectedNodes = new boolean[MAX + 1]; // array to check if all nodes are checked
       for (Component c: componentList) {
           connectedNodes[c.getNode1()] = true;
           connectedNodes[c.getNode2()] = true;
       }
       //check empty array throw error
       /*for (int i = 0; i < MAX; i++) {
           if ((componentList.get(i).getNode1() == i && componentList.get(i).getNode2() == 0)|| (componentList.get(i).getNode1() == i && componentList.get(i).getNode2() == i+1) || (componentList.get(i).getNode1() == MAX - 1 && componentList.get(i).getNode2() == 0)) {
               connectedNodes++;
               //System.out.println(connectedNodes + " " + MAX);
           }
       }*/
       
       for (int i = 0; i < MAX + 1; i++) {
           if (!connectedNodes[i]) { //checks if all nodes are there
                throw new NodeDisconnectException("The nodes must form a complete circuit, from 0 to " + MAX +  "(last component must connect back to 0). Please try again.");
           }
       } 
        
       
   }
    
}
