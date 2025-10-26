package org.infoins.utils.driver;

import org.infoins.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {}

    public static WebDriver createDriver() {
        ConfigReader.loadProperties();
        String browser = ConfigReader.getProperty("browser");
        String chromePath = ConfigReader.getProperty("chrome.driver.path");

        if (browser == null || browser.isBlank()) {
            browser = "chrome";
        }

        switch (browser.toLowerCase()) {
            case "chrome":
                if (chromePath != null && !chromePath.isBlank()) {
                    System.setProperty("webdriver.chrome.driver", chromePath);
                } else {
                    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
                }
                return new ChromeDriver();
            case "firefox":
                return new FirefoxDriver();
            case "edge":
                return new EdgeDriver();
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    public static WebDriverWait createWait(WebDriver driver) {
        String timeoutStr = ConfigReader.getProperty("wait.timeout.seconds");
        long timeout = 20L;
        try {
            if (timeoutStr != null && !timeoutStr.isBlank()) {
                timeout = Long.parseLong(timeoutStr.trim());
            }
        } catch (NumberFormatException ignored) {}
        return new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }
}


