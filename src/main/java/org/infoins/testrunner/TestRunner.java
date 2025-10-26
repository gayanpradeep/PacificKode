package org.infoins.testrunner;

import org.testng.TestNG;
import org.testng.xml.XmlSuite;

import java.util.ArrayList;
import java.util.List;

public class TestRunner {
    
    // Array of all your test classes - Add all test classes here
    private static final String[] TEST_CLASSES = {
            "org.infoins.pages.Login.LoginPage",
            "org.infoins.pages.Login.LogoutPage",
            "org.infoins.pages.AddCart.SearchItems",
            "org.infoins.pages.AddCart.AddCartProcess"
    };
    
    public static void main(String[] args) {
        System.out.println("=== Test Runner Starting ===");
        System.out.println("Loading test classes...");
        
        TestNG testng = new TestNG();
        
        // Convert string array to Class array
        List<Class<?>> testClasses = new ArrayList<>();
        for (String className : TEST_CLASSES) {
            try {
                Class<?> clazz = Class.forName(className);
                testClasses.add(clazz);
                System.out.println("✓ Added test class: " + className);
            } catch (ClassNotFoundException e) {
                System.err.println("✗ Test class not found: " + className);
                System.err.println("  Error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("✗ Error loading test class: " + className);
                System.err.println("  Error: " + e.getMessage());
            }
        }
        
        if (testClasses.isEmpty()) {
            System.err.println("No test classes were loaded successfully!");
            System.err.println("Please check the class names in TEST_CLASSES array.");
            System.exit(1);
        }
        

        testng.setTestClasses(testClasses.toArray(new Class[0]));

        testng.setParallel(XmlSuite.ParallelMode.NONE);
        testng.setThreadCount(1);
        
        System.out.println("\n=== Test Execution Configuration ===");
        System.out.println("Total test classes loaded: " + testClasses.size());
        System.out.println("Execution mode: Sequential (one by one)");
        System.out.println("Thread count: 1");
        System.out.println("=====================================\n");
        
        try {
            // Run the tests
            testng.run();
            
            System.out.println("\n=== Test Execution Summary ===");
            System.out.println("Test execution completed!");
            System.out.println("Check reports folder for detailed results.");
            
        } catch (Exception e) {
            System.err.println("Test execution failed: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
