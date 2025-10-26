package org.infoins.pages.AddCart;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.infoins.utils.driver.DriverFactory;
import org.infoins.utils.login.LoginUser;
import org.infoins.utils.scroll.ScrollDownUtil;
import org.infoins.utils.type.TypingUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Properties;

public class AddCartProcess {
    private WebDriver driver;
    private Properties config;
    private ExtentReports extent;
    private ExtentTest test;
    private WebDriverWait wait;
    private LoginUser loginUser;
    private ScrollDownUtil scrollDownUtil;

    @BeforeMethod
    public void beforeMethod() {
        // Initialize driver and utilities
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
        wait = DriverFactory.createWait(driver);
        loginUser = new LoginUser(driver);
        scrollDownUtil = new ScrollDownUtil();

        // Initialize Extent Report
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/SelectItem-report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Gayan");
        extent.setSystemInfo("Driver", "Chrome");

        // Create test instance
        test = extent.createTest("Select Items Test")
                .assignAuthor("Gayan")
                .assignCategory("Select Items");

        // Initialize config
        config = new Properties();
        try {
            config.load(getClass().getClassLoader().getResourceAsStream("config.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void selectItemTest() {
        try{
            boolean loginResult = loginUser.login();
            if (!loginResult) {
                test.log(Status.FAIL, "Login failed - cannot proceed");
                Assert.fail("Login failed");
                return;
            }

            //Search Cake
            try{
                WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-input")));
                searchInput.click();

                String searchName = config.getProperty("searchName");
                TypingUtils.typeSlowly(searchInput, searchName, 20);
                test.log(Status.INFO, "Entered search keyword: " + searchName);

                WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("search_btn")));
                searchButton.click();
                test.log(Status.PASS, "Clicked search button successfully");

            }catch(Exception e){
                test.log(Status.FAIL, "Failed to perform search: " + e.getMessage());
                Assert.fail("Search operation failed: " + e.getMessage());
            }

            //Click Side bar
            try {
                String optionName = config.getProperty("shopOption");
                WebElement optionElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space(text())='" + optionName + "']")));
                optionElement.click();
                Thread.sleep(500);
                test.log(Status.PASS, "Successfully selected :" +optionName);

            } catch (Exception e) {
                test.log(Status.FAIL, "Failed to select option: " + e.getMessage());
                Assert.fail("Selection failed: " + e.getMessage());
            }

            //Search Cake name and select
            try{
                WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-input")));
                searchInput.click();

                // Type text slowly into the search bar
                String searchCakeName = config.getProperty("searchCakeName");
                TypingUtils.typeSlowly(searchInput, searchCakeName, 20);
                test.log(Status.INFO, "Entered search cake keyword: " + searchCakeName);

                // Wait until search button is clickable and click it
                WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("search_btn")));
                searchButton.click();
                test.log(Status.PASS, "Clicked search button successfully");

            }catch(Exception e){
                test.log(Status.FAIL, "Failed to perform search: " + e.getMessage());
                Assert.fail("Search operation failed: " + e.getMessage());
            }

            //Select Cake
            try {
                String productName = config.getProperty("searchCakeName");
                WebElement productElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='catalogueV2heading' and normalize-space(text())='" + productName + "']")));
                productElement.click();

                test.log(Status.PASS, "Successfully clicked on product section: " + productName);

            } catch (Exception e) {
                test.log(Status.FAIL, "Failed to click product section: " + e.getMessage());
                Assert.fail("Click on product section failed: " + e.getMessage());
            }

            //Add item
            try {
                WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("addtocartbutton")));
                addToCartButton.click();
                test.log(Status.PASS, "Successfully clicked 'Add to Cart' button");

            } catch (Exception e) {
                test.log(Status.FAIL, "Failed to click 'Add to Cart' button: " + e.getMessage());
                Assert.fail("Add to Cart action failed: " + e.getMessage());
            }

            //View Cart
            try {
                WebElement viewCartLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(text())='View Cart']")));
                viewCartLink.click();
                test.log(Status.PASS, "Successfully clicked 'View Cart' link");

            } catch (Exception e) {
                test.log(Status.FAIL, "Failed to click 'View Cart' link: " + e.getMessage());
                Assert.fail("View Cart click failed: " + e.getMessage());
            }



        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void tearDown() {

        try {
            Thread.sleep(4500);
            if (driver != null) {
                driver.quit();
            }
            if (extent != null) {
                extent.flush();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

}
