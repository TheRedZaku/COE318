package coe318.lab8;

import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Kevin L
 */
public class UserMain {
    
    
    
    //String userInput;
    private static int voltageIndex, resistorIndex, arrayIndex;
    
    public static void main(String[] args) {
        double test = 0;
        
        boolean validInput = false; //reruns the loop until the user inputs something that can actually be read by the program
        boolean whatType = false;
        
        
        
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> inputTokens;
        ArrayList<String> componentList;
        
        do{
            try {
                System.out.println("Enter a voltage source or resistor: ");
                //userInput = scanner.nextLine();
                
                Scan tokens = new Scan(scanner.nextLine());
                
                inputTokens = tokens.getTokens();
                
                
                //inputTokens = Scan.tokenizer(scanner.nextLine());
                //test = Double.parseDouble(tokens.get(inputTokens.size() - 1));
                //validInput = true;
                for (int i = 0; i < inputTokens.size(); i++) {
                    System.out.println(inputTokens.get(i));
                } //test to see if the tokens are stored correctly
                
                //UserMain.setArrayIndex(arrayIndex + 3);
                arrayIndex +=3; //increment the current index by 3, since inside the program it is actually used to initialize 4 spots in the array
                
                
                
            } catch (IndexOutOfBoundsException io) {
                System.out.println("Your input is incorrect. Please try again.");
            } catch (NumberFormatException nfe) {
                System.out.println("last value must be a valid double. Please try again.");
            }
        } while (!validInput);
            
        if (whatType) {
            System.out.println("Successfully created a voltage source.");
        } else {
            System.out.println("Successfully created a resistor.");
        }
        
        
    
    }

    public void setArrayIndex(int arrayIndex) {
        this.arrayIndex = arrayIndex;
    }
}
