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
    
    public Scan(String userInput) {
        
        StringTokenizer strtotok = new StringTokenizer(userInput, " ");//string to token *
        //delimits the input string into individual strings
        while (strtotok.hasMoreElements()) {
            tokens.add(strtotok.nextToken()); //adds each string into an array
        }
    }
    
    /*public static ArrayList<String> tokenizer(String userInput) {
        ArrayList<String> tokens = new ArrayList<>();
        StringTokenizer strtotok = new StringTokenizer(userInput, " ");//string to token *
        //delimits the input string into individual strings
        while (strtotok.hasMoreElements()) {
            tokens.add(strtotok.nextToken()); //adds each string into an array
        }
        return tokens;
    }*/
    public ArrayList<String> sortComponents(ArrayList<String> inputArray, int componentIndex, int arrayIndex) {
        ArrayList<String> outputArray = null;
            outputArray.add(inputArray.get(arrayIndex) + componentIndex); //converts the array to SPICE format, with V1, or R1, as an example
            outputArray.add(inputArray.get(arrayIndex+1)); //adds node1 to the array
            outputArray.add(inputArray.get(arrayIndex+2)); //adds node2 to the array
            outputArray.add(inputArray.get(arrayIndex+3)); //adds the value of the component to the array
        return outputArray;
    }
    //going to keep things from breaking by using this for both resistors and voltage sources
    

    public ArrayList<String> getTokens() {
        return tokens;
    }
    
    //this clas is solely for organizing the tokens that come from the input.
    
        
}
