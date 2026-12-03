package coe318.lab8;

import java.util.ArrayList;
import java.util.StringTokenizer;
/**
 *
 * @author Kevin L
 */
public class Scan {
    String userInput;
    ArrayList<String> tokens = new ArrayList<>();
    
    /*public Scan(String userInput) {
        
        StringTokenizer strtotok = new StringTokenizer(userInput, " ");//string to token *
        //delimits the input string into individual strings
            tokens.add(strtotok.nextToken());
            if (tokens.get(0).equalsIgnoreCase("r") || tokens.get(0).equalsIgnoreCase("v")) {
                while (strtotok.hasMoreElements()) {
                    tokens.add(strtotok.nextToken()); //adds each string into an array
                }
            } else {
                tokens.remove(0);
                // throws an exception ig
            }
        UserMain.setComponentList(this.sortComponents(inputTokens, voltageIndex, resistorIndex, arrayIndex));
        tokens.clear(); //emptys the list, since it acts like a temporary, and index 0 will always match
        //you won't need to find the current index inside of this program that way
    }*/
    
    /*public static ArrayList<String> tokenizer(String userInput) {
        ArrayList<String> tokens = new ArrayList<>();
        StringTokenizer strtotok = new StringTokenizer(userInput, " ");//string to token *
        //delimits the input string into individual strings
        while (strtotok.hasMoreElements()) {
            tokens.add(strtotok.nextToken()); //adds each string into an array
        }
        return tokens;
    }*/
    /*public ArrayList<String> sortComponents(ArrayList<String> inputArray, int voltageIndex, int resistorIndex, int arrayIndex) {
        ArrayList<String> outputArray = new ArrayList<String>();
        
        if (inputArray.get(arrayIndex).equals("V")) {
            outputArray.add(inputArray.get(arrayIndex).toUpperCase() + voltageIndex);
            UserMain.setVoltageIndex(voltageIndex++);
        } else {
            outputArray.add(inputArray.get(arrayIndex).toUpperCase() + resistorIndex);
            UserMain.setResistorIndex(resistorIndex++);
        }
         //converts the array to SPICE format, with V1, or R1, as an example
            outputArray.add(String.valueOf(Math.abs(Integer.parseInt(inputArray.get(arrayIndex+1))))); //adds node1 to the array
            outputArray.add(String.valueOf(Math.abs(Integer.parseInt(inputArray.get(arrayIndex+2))))); //adds node2 to the array
            outputArray.add(inputArray.get(arrayIndex+3)); //adds the value of the component to the array
            UserMain.setArrayIndex(arrayIndex+=3); //increment the current index by 3, since inside the program it is actually used to initialize 4 spots in the array
        return outputArray;
    }*/
    //going to keep things from breaking by using this for both resistors and voltage sources
    

    public ArrayList<String> getTokens() {
        return tokens;
    }
    
    //this clas is solely for organizing the tokens that come from the input.
    
        
}
