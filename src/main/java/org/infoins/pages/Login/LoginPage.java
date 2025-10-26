package org.infoins.pages.Login;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.infoins.utils.ConfigReader;
import org.infoins.utils.type.TypingUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Properties;

public class LoginPage {

    private WebDriver driver;
    private Properties config;
    private ExtentReports extent;
    private ExtentTest test;

    @BeforeSuite
    public void beforeSuite() {
        ConfigReader.loadProperties();
        config = new Properties();
        config.setProperty("url", ConfigReader.getProperty("url"));
        config.setProperty("username", ConfigReader.getProperty("username"));
        config.setProperty("password", ConfigReader.getProperty("password"));

        System.out.println("URL :" + ConfigReader.getProperty("url"));
        System.out.println("Username :" + ConfigReader.getProperty("username"));
        System.out.println("Password :" + ConfigReader.getProperty("password"));
    }

    @BeforeMethod
    public void setup() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/login-report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Pradeep");
        extent.setSystemInfo("Driver", "Chrome");
        extent.setSystemInfo("Driver Path", "drivers/chromedriver.exe");

        // Launch browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Create test
        test = extent.createTest("Kapruka Login Page")
                .assignAuthor("Gayan")
                .assignCategory("Login Test");

    }

    @Test
    public void loginTest() {
        try{
            driver.get(config.getProperty("url"));
            test.log(Status.PASS, "Navigated to login page");

            //Enter username
            WebElement username = driver.findElement(By.name("email"));
            TypingUtils.typeSlowly(username, config.getProperty("username"), 10);
//            username.sendKeys(config.getProperty("username"));
            test.log(Status.PASS, "Enter email");

            //Enter Password
            WebElement password = driver.findElement(By.name("password"));
            TypingUtils.typeSlowly(password, config.getProperty("password"), 10);
//            password.sendKeys(config.getProperty("password"));
            test.log(Status.PASS, "Enter password");

            //Login
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.name("Login")));
            loginButton.click();
            test.log(Status.PASS, "Click login button");

            //Validation name
            String expectedName = "\uD83D\uDC64Pradeep Sampath";
            WebElement customerNameElement = driver.findElement(By.cssSelector("h1.acc_name.acN"));
            String actualName = customerNameElement.getText().trim();

            // Validate
            try {
                Assert.assertEquals(actualName, expectedName);
                test.log(Status.PASS, "Customer name is correct: " + actualName);
                System.out.println("Customer name validation passed: " + actualName);
            } catch (AssertionError e) {
                test.log(Status.FAIL, "Customer name validation failed. Expected: " + expectedName + ", but found: " + actualName);
                System.out.println("Customer name validation failed. Expected: " + expectedName + ", but found: " + actualName);
            }


        }catch (Exception e){
            test.log(Status.INFO, "Login Failed " + e.getMessage());
            throw e;
        }
    }

    @AfterSuite
//    public void report() {
//        if (extent != null) {
//            extent.flush();
//        }
//    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (extent != null) {
            extent.flush();
        }
    }


}
