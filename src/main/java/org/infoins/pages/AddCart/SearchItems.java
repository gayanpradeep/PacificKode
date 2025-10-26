package org.infoins.pages.AddCart;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.infoins.utils.driver.DriverFactory;
import org.infoins.utils.login.LoginUser;
import org.infoins.utils.scroll.ScrollDownSlwUtil;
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

public class SearchItems {
    private WebDriver driver;
    private Properties config;
    private ExtentReports extent;
    private ExtentTest test;
    private WebDriverWait wait;
    private LoginUser loginUser;
    private ScrollDownUtil scrollDownUtil;
    private ScrollDownSlwUtil scrollDownSlwUtil;

    @BeforeMethod
    public void beforeMethod() {
        // Initialize driver and utilities
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
        wait = DriverFactory.createWait(driver);
        loginUser = new LoginUser(driver);
        scrollDownUtil = new ScrollDownUtil();
        scrollDownSlwUtil = new ScrollDownSlwUtil();

        // Initialize Extent Report
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/searchItem-report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Gayan");
        extent.setSystemInfo("Driver", "Chrome");

        // Create test instance
        test = extent.createTest("Search Items Test")
                .assignAuthor("Gayan")
                .assignCategory("Search Items");

        // Initialize config
        config = new Properties();
        try {
            config.load(getClass().getClassLoader().getResourceAsStream("config.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Test
    public void searchItems() {
        try {
            boolean loginResult = loginUser.login();
            if (!loginResult) {
                test.log(Status.FAIL, "Login failed - cannot proceed");
                Assert.fail("Login failed");
                return;
            }

            //Enter name to search bar
            try{
                WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-input")));
                searchInput.click();

                String searchName = config.getProperty("searchName"); // or "Cake"
                TypingUtils.typeSlowly(searchInput, searchName, 20);
                test.log(Status.INFO, "Entered search keyword: " + searchName);

                WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("search_btn")));
                searchButton.click();
                test.log(Status.PASS, "Clicked search button successfully");

            }catch(Exception e){
                test.log(Status.FAIL, "Failed to perform search: " + e.getMessage());
                Assert.fail("Search operation failed: " + e.getMessage());
            }

            //Scroll down & Show
            ScrollDownSlwUtil scrollDownSlwUtil = new ScrollDownSlwUtil();
            scrollDownSlwUtil.scrollDownSlow(driver,1000,50,500);

            Thread.sleep(5000);

        }catch (Exception e){
            test.log(Status.FAIL, e.getMessage());
            Assert.fail( e.getMessage());
        }

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (extent != null) {
            extent.flush();
        }
    }
}
