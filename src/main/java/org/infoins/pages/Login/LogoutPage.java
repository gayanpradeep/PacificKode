package org.infoins.pages.Login;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.infoins.utils.driver.DriverFactory;
import org.infoins.utils.login.LoginUser;
import org.infoins.utils.scroll.ScrollDownUtil;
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

public class LogoutPage {
    private WebDriver driver;
    private Properties config;
    private ExtentReports extent;
    private ExtentTest test;
    private WebDriverWait wait;
    private LoginUser loginUser;
    private ScrollDownUtil scrollDownUtil;

    @BeforeMethod
    public void setup() {
        // Initialize driver and utilities
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
        wait = DriverFactory.createWait(driver);
        loginUser = new LoginUser(driver);
        scrollDownUtil = new ScrollDownUtil();

        // Initialize Extent Report
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/logout-report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Gayan");
        extent.setSystemInfo("Driver", "Chrome");

        // Create test instance
        test = extent.createTest("Logout Test")
                .assignAuthor("Gayan")
                .assignCategory("Logout");
    }

    @Test
    public void logout() {
        try {
            boolean loginResult = loginUser.login();
            if (!loginResult) {
                test.log(Status.FAIL, "Login failed - cannot proceed");
                Assert.fail("Login failed");
                return;
            }

            // Scroll down
            Thread.sleep(1500);
            scrollDownUtil.scrollByPixels(driver, 1500);

            // Logout process
            WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class, 'logOut')]")));
            logoutButton.click();
            test.log(Status.PASS, "Logout successful");
            Thread.sleep(1500);

        } catch (Exception e) {
            test.log(Status.FAIL, "Logout failed: " + e.getMessage());
            Assert.fail("Logout failed: " + e.getMessage());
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
