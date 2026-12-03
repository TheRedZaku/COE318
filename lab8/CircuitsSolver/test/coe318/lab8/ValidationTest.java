package coe318.lab8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * This class is used to test 2 methods for the expected result.
 * @author Kevin L
 */
public class ValidationTest {
    
    /**
     * No need for constructor
     */
    public ValidationTest() {
    }
    
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }
    
    /**
     * Test to check if the method "isValid" is working
     */
    @Test
    public void testIsValid() {
        System.out.println("testing isValid...");
        String input = "r";
        Scanner scanner = new Scanner(System.in);
        Validation check = new Validation();
        boolean result = check.isValid(input, scanner);
        assertTrue(result);
        System.out.println("isValid completed successfully.");
    }
    
    /**
     * Test to check if the method "isSpiceOrEndOrContinue" is working
     */
    @Test
    public void testIsSpiceOrEndOrContinue() {
        System.out.println("testing isSpiceOrEndOrContinue...");
        ArrayList<Component> componentList = new ArrayList<>();
        Validation check = new Validation();
        componentList.add(new VoltageSource("v", 1, 2 ,3, 1));
        componentList.add(new VoltageSource("v", 0, 1, 4, 2));
        String testString = "spice";
        int expResult = -1;
        int result = check.isEndOrSpiceOrContinue(testString, componentList);
        assertEquals(expResult, result, 0);
        System.out.println("isSpiceOrEndOrContinue completed successfully.");
    }

}
