package coe318.lab8;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
/**
 *
 * @author Kevin L
 */

/**
 * This is the main class, that generates a list of voltage or resistor components, while performing input validation checks on the user input.
 * 
 * This method will run until "end" is called. "spice" will list out the total components from a stored ArrayList
 * 
 *                          @param voltageIndex tracks the current index for the voltages and how attaches it to the object (VoltageSource class)
 * 
 *                          @param resistorIndex tracks the current index for the resistors and attaches it to the object (Resistor class)
 * 
 *                          @param componentList stores the list of valid components into one array list                      
 * 
 */

public class UserMain {
    
    //String userInput;
    private static int voltageIndex = 1, resistorIndex = 1;
            //arrayNumber = 0;
    //arrayNumber must be 1 since if you have 1 component, it has 0, and 1 nodes (at least)
    //private static final int MIN = 0;
    private static ArrayList<Component> componentList = new ArrayList<>();

    
    public static void main(String[] args) { 
       //double test = 0;
        
        boolean reloop = true; //reruns the loop until the user inputs something that can actually be read by the program
        //boolean whatType = false;
        
        String testName; //component name
        int testNode1 = 0, testNode2 = 0;
        double testValue; //test source or resistor value
        
        Scanner scanner = new Scanner(System.in);
        Validation checker = new Validation();
        ArrayList<String> inputTokens;
        //ArrayList<Component> componentList = new ArrayList<>();
        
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
                                voltageIndex++;
                            } else {
                                //scanner.skip("\n");
                                //scanner.nextLine();
                                componentList.add(new Resistor(testName, testNode1, testNode2, testValue, resistorIndex));
                                resistorIndex++;
                            }
                            System.out.println("Enter a component to continue:\nOr enter spice/end");
                            //arrayNumber++;
                        } // no else, it will just rerun the do while
                    }
                }
                //userInput = scanner.nextLine();
                //Scan scan = new Scan(scanner.nextLine());
                //inputTokens = scan.getTokens();
                //componentList = tokens.sortComponents(inputTokens, voltageIndex, resistorIndex, arrayIndex);
                //inputTokens = Scan.tokenizer(scanner.nextLine());
                //test = Double.parseDouble(tokens.get(inputTokens.size() - 1));
                //validInput = true;
                //for (int i = 0; i < inputTokens.size(); i++) {
                //System.out.println(inputTokens.get(i));
                //System.out.println(componentList.get(i));
                //} //test to see if the tokens are stored correctly
                //UserMain.setArrayIndex(arrayIndex + 3);
                                
                testNode1 = 0;
                testNode2 = 0;
            } catch (NodeDisconnectException nde) {
                System.out.println(nde.getMessage());
            } catch (NotStringException nse) {    
                System.out.println(nse.getMessage());
            //} catch (IndexOutOfBoundsException io) {
                //System.out.println("Your input is incorrect. Please try again.");
            } catch (NumberFormatException nfe) {
                System.out.println("value must be a valid double/Integer. Please try again."); //exception for nodes?
            } catch (InputMismatchException ime) {
                System.out.println("The nodes must be INTEGER values, and the component value must be a valid DOUBLE. Please try again.");
            } catch (SameNodeException sne) {
                System.out.println(sne.getMessage());
            } catch (IllegalArgumentException iae) {
                System.out.println(iae.getMessage());
            }
            scanner.nextLine(); //clear out the scanner

        } while (reloop);
            
        /*
        if (whatType) {
            System.out.println("Successfully created a voltage source.");
        } else {
            System.out.println("Successfully created a resistor.");
        }
        */
    
    }

    public static void setVoltageIndex(int voltageIndex) {
        UserMain.voltageIndex = voltageIndex;
    }

    public static void setResistorIndex(int resistorIndex) {
        UserMain.resistorIndex = resistorIndex;
    }

    public static void setComponentList(ArrayList<Component> componentList) {
        UserMain.componentList = componentList;
    }

    public static ArrayList<Component> getComponentList() {
        return componentList;
    }
    
    
    
}
