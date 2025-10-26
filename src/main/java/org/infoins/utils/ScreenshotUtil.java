package org.infoins.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for capturing screenshots and attaching them to Extent reports
 */
public class ScreenshotUtil {
    
    /**
     * Captures screenshot and returns the file path
     * @param driver - WebDriver instance
     * @param testName - Name of the test for file naming
     * @param stepName - Name of the step where screenshot is taken
     * @return String path of the saved screenshot file, or null if failed
     */
    public static String captureScreenshot(WebDriver driver, String testName, String stepName) {
        try {
            // Create screenshots directory with absolute path
            File screenshotsDir = new File(System.getProperty("user.dir") + File.separator + "screenshots");
            if (!screenshotsDir.exists()) {
                boolean created = screenshotsDir.mkdirs();
                System.out.println("Screenshots directory created: " + created);
            }
            
            // Generate timestamp for unique file naming
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
            String timestamp = LocalDateTime.now().format(formatter);
            
            // Create filename with clean step name (replace spaces and special characters)
            String cleanStepName = stepName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileName = testName + "_" + cleanStepName + "_" + timestamp + ".png";
            String filePath = screenshotsDir.getAbsolutePath() + File.separator + fileName;
            
            // Take screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(filePath);
            
            // Copy screenshot to destination
            FileHandler.copy(sourceFile, destinationFile);
            
            // Verify file was created and is readable
            if (destinationFile.exists() && destinationFile.canRead()) {
                System.out.println("Screenshot captured successfully: " + filePath);
                System.out.println("File size: " + destinationFile.length() + " bytes");
                return filePath;
            } else {
                System.err.println("Screenshot file was not created properly: " + filePath);
                return null;
            }
            
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            System.err.println("Unexpected error during screenshot capture: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Captures screenshot and attaches it to the Extent report
     * @param driver - WebDriver instance
     * @param test - ExtentTest instance for report attachment
     * @param testName - Name of the test
     * @param stepName - Name of the step
     * @param status - Status of the test step
     */
    public static void captureAndAttachScreenshot(WebDriver driver, ExtentTest test, String testName, String stepName, Status status) {
        String screenshotPath = captureScreenshot(driver, testName, stepName);
        if (screenshotPath != null) {
            try {
                // Create relative path for Extent report
                String relativePath = "screenshots" + File.separator + new File(screenshotPath).getName();
                
                // Attach screenshot to report
                test.log(status, stepName + " - Screenshot: " + 
                    test.addScreenCaptureFromPath(relativePath));
                
                System.out.println("Screenshot attached to report with relative path: " + relativePath);
            } catch (Exception e) {
                System.err.println("Failed to attach screenshot to report: " + e.getMessage());
                test.log(status, stepName + " - Screenshot captured but failed to attach: " + screenshotPath);
            }
        } else {
            test.log(status, stepName + " - Failed to capture screenshot");
        }
    }
    
    /**
     * Captures screenshot and attaches it to the Extent report with custom message
     * @param driver - WebDriver instance
     * @param test - ExtentTest instance for report attachment
     * @param testName - Name of the test
     * @param stepName - Name of the step
     * @param status - Status of the test step
     * @param customMessage - Custom message to include in the report
     */
    public static void captureAndAttachScreenshot(WebDriver driver, ExtentTest test, String testName, String stepName, Status status, String customMessage) {
        String screenshotPath = captureScreenshot(driver, testName, stepName);
        if (screenshotPath != null) {
            try {
                // Create relative path for Extent report
                String relativePath = "screenshots" + File.separator + new File(screenshotPath).getName();
                
                // Attach screenshot to report with custom message
                test.log(status, customMessage + " - Screenshot: " + 
                    test.addScreenCaptureFromPath(relativePath));
                
                System.out.println("Screenshot attached to report with relative path: " + relativePath);
            } catch (Exception e) {
                System.err.println("Failed to attach screenshot to report: " + e.getMessage());
                test.log(status, customMessage + " - Screenshot captured but failed to attach: " + screenshotPath);
            }
        } else {
            test.log(status, customMessage + " - Failed to capture screenshot");
        }
    }
    
    /**
     * Captures screenshot without attaching to report (useful for manual screenshot capture)
     * @param driver - WebDriver instance
     * @param fileName - Custom filename for the screenshot
     * @return String path of the saved screenshot file, or null if failed
     */
    public static String captureScreenshotWithCustomName(WebDriver driver, String fileName) {
        try {
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File("screenshots");
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Add timestamp to filename if not already present
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
            String timestamp = LocalDateTime.now().format(formatter);
            String filePath = "screenshots/" + fileName + "_" + timestamp + ".png";
            
            // Take screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(filePath);
            
            // Copy screenshot to destination
            FileHandler.copy(sourceFile, destinationFile);
            
            System.out.println("Screenshot captured: " + filePath);
            return filePath;
            
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Gets the current timestamp formatted for file naming
     * @return Formatted timestamp string
     */
    public static String getCurrentTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        return LocalDateTime.now().format(formatter);
    }
    
    /**
     * Verifies if a screenshot file exists and is readable
     * @param filePath - Path to the screenshot file
     * @return true if file exists and is readable, false otherwise
     */
    public static boolean verifyScreenshot(String filePath) {
        if (filePath == null) {
            System.err.println("Screenshot path is null");
            return false;
        }
        
        File screenshotFile = new File(filePath);
        if (!screenshotFile.exists()) {
            System.err.println("Screenshot file does not exist: " + filePath);
            return false;
        }
        
        if (!screenshotFile.canRead()) {
            System.err.println("Screenshot file cannot be read: " + filePath);
            return false;
        }
        
        if (screenshotFile.length() == 0) {
            System.err.println("Screenshot file is empty: " + filePath);
            return false;
        }
        
        System.out.println("Screenshot verification successful:");
        System.out.println("  File: " + filePath);
        System.out.println("  Size: " + screenshotFile.length() + " bytes");
        System.out.println("  Last modified: " + new java.util.Date(screenshotFile.lastModified()));
        
        return true;
    }
    
    /**
     * Lists all screenshot files in the screenshots directory
     */
    public static void listScreenshots() {
        File screenshotsDir = new File(System.getProperty("user.dir") + File.separator + "screenshots");
        if (!screenshotsDir.exists()) {
            System.out.println("Screenshots directory does not exist: " + screenshotsDir.getAbsolutePath());
            return;
        }
        
        File[] files = screenshotsDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));
        if (files == null || files.length == 0) {
            System.out.println("No screenshot files found in: " + screenshotsDir.getAbsolutePath());
            return;
        }
        
        System.out.println("Found " + files.length + " screenshot(s) in: " + screenshotsDir.getAbsolutePath());
        for (File file : files) {
            System.out.println("  " + file.getName() + " (" + file.length() + " bytes)");
        }
    }
}
