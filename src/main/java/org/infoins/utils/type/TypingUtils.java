package org.infoins.utils.type;

import org.openqa.selenium.WebElement;

public class TypingUtils {

    // Private constructor to prevent object creation
    private TypingUtils() {}

    public static void typeSlowly(WebElement element, String text, int delayInMillis) {
        try {
            for (char c : text.toCharArray()) {
                element.sendKeys(String.valueOf(c));
                Thread.sleep(delayInMillis);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Typing interrupted: " + e.getMessage(), e);
        }
    }
}
