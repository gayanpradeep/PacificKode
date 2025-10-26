package org.infoins.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.infoins.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {

        // Load config properties
        ConfigReader.loadProperties();
        String url = ConfigReader.getProperty("url");

        //Set up Extent Report
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-report.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        //Add System Info
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Admin");
        extent.setSystemInfo("Driver", "Chrome");
        extent.setSystemInfo("Driver Path", "drivers/chromedriver.exe");

        // Set ChromeDriver system property
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

        //Launch browser
        WebDriver driver = new ChromeDriver();

        // 5️⃣ Start a test
        ExtentTest test = extent.createTest("Open URL Test")
                .assignAuthor("QA Team")
                .assignCategory("Smoke Test");

        try {
            driver.manage().window().maximize();
            driver.get(url);
            test.log(Status.PASS, "Navigated to URL: " + url);

        } catch (Exception e) {
            test.log(Status.FAIL, "Test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
            extent.flush();
            System.out.println("Test completed. Report generated at: reports/extent-report.html");
        }
    }
}
