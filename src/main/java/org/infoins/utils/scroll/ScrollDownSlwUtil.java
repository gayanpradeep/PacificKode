package org.infoins.utils.scroll;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class ScrollDownSlwUtil {

    public void scrollDownSlow(WebDriver driver, int totalPixels, int step, int delayMillis) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        int scrolled = 0;
        while (scrolled < totalPixels) {
            int scrollBy = Math.min(step, totalPixels - scrolled);
            js.executeScript("window.scrollBy(0, arguments[0]);", scrollBy);
            scrolled += scrollBy;

            try {
                Thread.sleep(delayMillis); // pause between steps
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
