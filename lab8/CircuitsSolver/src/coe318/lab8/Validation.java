package coe318.lab8;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * This class is responsible for all the error handling and checking of the main program's components list.
 * 
 * @author Kevin L
 */
public class Validation {
    
    /**
     * responsible for checking if the scanner is taking in a resistor or voltage source, and not some other component/string.
     * 
     * @param test the string that we want to test
     * 
     * @param scanner comes from UserMain; instead of making a new scanner object we can reuse the original one to flush out the input in preparation for the next inputs
     * 
     * @return a true if the string matches "r" or "v" and false otherwise
     * 
     */
    public boolean isValid(String test, Scanner scanner) {
        if (test.equalsIgnoreCase("r") || test.equalsIgnoreCase("v")) {
            return true; //this is a valid input.
        } else {
            scanner.nextLine();
            throw new NotStringException("This is not a resistor or a voltage source. Please try again.");
        }
              
    }
    
    /**
     * Checks if the user is trying to make a new component, or wants to check spice or simply end the program.
     * 
     * @param test the input string that is being read
     * @param componentList the list of objects currently stored
     * @return an int of 1 if they want to end the program, -1 if they want spice, and 0 if it is regular operation
     */
    public int isEndOrSpiceOrContinue(String test, ArrayList<Component> componentList) {
        if (test.equalsIgnoreCase("end")) {
            return 1; //1 is to end the program
        } else if (test.equalsIgnoreCase("spice")) {
            allNodesVisited(componentList);
            return -1; //-1 is spice
        } else {
            return 0; //0 is for continuing
        }
    }
    
   /**
    * This checks if 2 of the same nodes are on the same one (in real life this would probably explode)
    * @param node1 the first node of the component
    * @param node2 the second node of the object
    * 
    * @throws SameNodeException when the nodes are the same, since that means the component loops in on itself
    */
   public void areNodesIdentical(int node1, int node2) {
       if (node1 == node2) {
           throw new SameNodeException("The component cannot start and end at the same node. Please try again.");
       }
   }
   
   /**
    * checks if the nodes have all been visited from 0, 1,..n-1
    * @param componentList the list of objects currently stored
    * 
    * @throws NodeDisconnectException when the nodes currently in componentList do not all connect to form a loop
    */
   public void allNodesVisited(ArrayList<Component> componentList) {
       
       int MAX = -1;
       ArrayList<Boolean> visitedNodes = new ArrayList<>(); //array to check if a node has been visited
       //set to -1, so that if it doesn't get updated, the program will throw an error.
       
       for (Component c : componentList) {
           if (c.getNode1() > MAX) {
               MAX = c.getNode1();
           }
           if (c.getNode2() > MAX) {
               MAX = c.getNode2();
           }
           //sets the max node value
       }
       
       if (MAX == -1) {
           throw new MissingComponentException("There are no components initialized. Why don't you make one?");
       }
       
       for (int i = 0; i < MAX + 1; i++) {
           visitedNodes.add(Boolean.FALSE); 
       }
       
       for (Component c: componentList) {
           visitedNodes.set(c.getNode1(),true);
           visitedNodes.set(c.getNode2(), true);
       }
       
       for (int i = 0; i < MAX + 1; i++) {
           if (!visitedNodes.get(i)) {
                throw new NodeDisconnectException("The nodes must form a complete circuit, from 0 to " + MAX +  "(Missing node " + i + "). Please try again.");
           }

       } 
       
   }
    
}
