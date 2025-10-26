package org.infoins.utils.login;

import com.aventstack.extentreports.Status;
import org.infoins.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Properties;

public class LoginUser {

    private WebDriver driver;
    private Properties config;

    public LoginUser(WebDriver driver) {
        this.driver = driver;
        this.config = new Properties();
        // Load configuration properties
        ConfigReader.loadProperties();
        config.setProperty("url", ConfigReader.getProperty("url"));
        config.setProperty("username", ConfigReader.getProperty("username"));
        config.setProperty("password", ConfigReader.getProperty("password"));
    }

    /**
     * Performs user login with the configured credentials
     * @return true if login is successful, false otherwise
     */
    public boolean login() {
        try {
            driver.get(config.getProperty("url"));
            System.out.println("Navigated to URL: " + config.getProperty("url"));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Enter email
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
            emailField.clear();
            emailField.sendKeys(config.getProperty("username"));
            System.out.println("Entered email: " + config.getProperty("username"));

            // Enter password
            WebElement passwordField = driver.findElement(By.name("password"));
            passwordField.clear();
            passwordField.sendKeys(config.getProperty("password"));
            System.out.println("Entered password");

            // Click Login button
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.name("Login")));
            loginButton.click();
            System.out.println("Login Successful");

            // Wait for redirection (update selector based on dashboard page)
            wait.until(ExpectedConditions.urlContains("accountView.jsp"));
            System.out.println("Login successful! Redirected to account view page.");
            return true;

        } catch (Exception e) {
            System.err.println("Login failed: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Performs user login with custom credentials
     */
//    public boolean login(String username, String password) {
//        try {
//            driver.get(config.getProperty("url"));
//            System.out.println("Navigated to URL: " + config.getProperty("url"));
//
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//            // Enter email
//            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
//            emailField.clear();
//            emailField.sendKeys(username);
//            System.out.println("Entered email: " + username);
//
//            // Enter password
//            WebElement passwordField = driver.findElement(By.name("password"));
//            passwordField.clear();
//            passwordField.sendKeys(password);
//            System.out.println("Entered password");
//
//            // Click Login button
//            WebElement loginButton = driver.findElement(By.name("Login"));
//            loginButton.click();
//            System.out.println("Clicked Login button");
//
//            // Wait for redirect
//            wait.until(ExpectedConditions.urlContains("accountView.jsp"));
//            System.out.println("Login successful! Redirected to account view page.");
//            return true;
//
//        } catch (Exception e) {
//            System.err.println("Login failed: " + e.getMessage());
//            e.printStackTrace();
//            return false;
//        }
//    }

    /**
     * Checks if user is logged in (by verifying URL or specific element)
     */
    public boolean isLoggedIn() {
        try {
            return driver.getCurrentUrl().contains("accountView.jsp");
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getUsername() {
        return config.getProperty("username");
    }

    public String getUrl() {
        return config.getProperty("url");
    }
}
