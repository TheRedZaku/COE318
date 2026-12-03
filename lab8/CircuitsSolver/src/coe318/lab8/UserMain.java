package coe318.lab8;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
/**
 * This is the main class, that generates a list of voltage or resistor components, while performing input validation checks on the user input.
 * 
 *                 @author Kevin L  
 * 
 */
public class UserMain {

    private static int voltageIndex = 1, resistorIndex = 1;

    private static ArrayList<Component> componentList = new ArrayList<>();

    /**
     * This is the main method where the majority of the program output is handled. 
     * 
     * @param args Not relevant
     * 
     */
    
    public static void main(String[] args) { 
        
        boolean reloop = true; //reruns the loop until the user inputs something that can actually be read by the program
        
        String testName; //component name
        int testNode1 = 0, testNode2 = 0;
        double testValue; //test source or resistor value
        
        Scanner scanner = new Scanner(System.in);
        Validation checker = new Validation();
        ArrayList<String> inputTokens;
        
        System.out.println("Enter a voltage source or resistor: ");

        do {
            try {
                
                testName = scanner.next();
                switch (checker.isEndOrSpiceOrContinue(testName, componentList)) {
                    case 1 -> reloop = false; //ends the do while loop, so input doesn't continue
                    case -1 -> {
                        for (Component i: UserMain.getComponentList()) {//might just make it a local instead of static
                            System.out.println(i);
                        }
                        System.out.println("Enter a component to continue:\nOr enter spice/end");
                    }
                    default -> {
                        //case 0 -> continue as normal
                        if (checker.isValid(testName, scanner)) { //can probably return void and just throw, and save myself from using the if statement
                            testNode1 = (scanner.nextInt());
                            testNode2 = (scanner.nextInt());
                            if (testNode1 < 0 || testNode2 < 0) {
                                throw new IllegalArgumentException("Input must be a positive node. Please try again.");
                            }
                            checker.areNodesIdentical(testNode1, testNode2);
                            testValue = scanner.nextDouble();
                            if (testName.equalsIgnoreCase("v")) {
                                //scanner.nextLine();
                                componentList.add(new VoltageSource(testName, testNode1, testNode2, testValue, voltageIndex));
                                setVoltageIndex(++voltageIndex);
                            } else {
                                //scanner.skip("\n");
                                //scanner.nextLine();
                                componentList.add(new Resistor(testName, testNode1, testNode2, testValue, resistorIndex));
                                setResistorIndex(++resistorIndex);
                            }
                            System.out.println("Enter a component to continue:\nOr enter spice/end");
                            //arrayNumber++;
                        } // no else, it will just rerun the do while
                    } 
                }
                
                
            } catch (NodeDisconnectException nde) {
                System.out.println(nde.getMessage());
            } catch (NotStringException nse) {    
                System.out.println(nse.getMessage());
            } catch (IndexOutOfBoundsException io) {
                System.out.println("Index (number of inputs) is incorrect (should have 4). Please try again.");
            } catch (NumberFormatException nfe) {
                System.out.println("value must be a valid double/Integer. Please try again."); //exception for nodes?
            } catch (InputMismatchException ime) {
                System.out.println("The nodes must be INTEGER values, and the component value must be a valid DOUBLE. Please try again.");
            } catch (SameNodeException sne) {
                System.out.println(sne.getMessage());
            } catch (IllegalArgumentException iae) {
                System.out.println(iae.getMessage());
            } catch (MissingComponentException mce) {
                System.out.println(mce.getMessage());
            }
            scanner.nextLine(); //clear out the scanner
            testNode1 = 0;
            testNode2 = 0;
            testValue = 0;
        } while (reloop);
            
    }

    /**
     * Sets the voltageIndex number to a new value
     * 
     * @param voltageIndex updates the current value
     */
    public static void setVoltageIndex(int voltageIndex) {
        UserMain.voltageIndex = voltageIndex;
    }
    
    /**
     * Sets the resistorIndex number to a new value
     * 
     * @param resistorIndex updates the current value
     */
    public static void setResistorIndex(int resistorIndex) {
        UserMain.resistorIndex = resistorIndex;
    }
    
    /**
     * Sets the componentList ArrayList to a new value
     * 
     * @param componentList updates the current ArrayList
     */
    public static void setComponentList(ArrayList<Component> componentList) {
        UserMain.componentList = componentList;
    }

    /**
     * Returns the list of components (the ArrayList)
     * @return the componentList
     * 
     */
    public static ArrayList<Component> getComponentList() {
        return componentList;
    }
    
    
    
}
