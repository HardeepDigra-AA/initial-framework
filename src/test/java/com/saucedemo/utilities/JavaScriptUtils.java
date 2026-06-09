package com.saucedemo.utilities;

import com.saucedemo.base.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils {
    private static final Logger logger = LogManager.getLogger(JavaScriptUtils.class);

    private static JavascriptExecutor getJSExecutor() {
        return (JavascriptExecutor) DriverFactory.getDriver();
    }

    /**
     * Clicks an element using JavaScript
     */
    public static void clickElementByJS(WebElement element) {
        try {
            logger.info("Clicking element using JavaScript.");
            getJSExecutor().executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            logger.error("Failed to click element via JS: " + e.getMessage(), e);
        }
    }

    /**
     * Scrolls the page down by a specified amount of pixels
     */
    public static void scrollPageDown(int pixels) {
        try {
            logger.info("Scrolling page down by " + pixels + " pixels.");
            getJSExecutor().executeScript("window.scrollBy(0," + pixels + ");");
        } catch (Exception e) {
            logger.error("Failed to scroll page down: " + e.getMessage(), e);
        }
    }

    /**
     * Scrolls to a specific element on the page
     */
    public static void scrollToElement(WebElement element) {
        try {
            logger.info("Scrolling to element: " + element.toString());
            getJSExecutor().executeScript("arguments[0].scrollIntoView(true);", element);
        } catch (Exception e) {
            logger.error("Failed to scroll to element: " + e.getMessage(), e);
        }
    }

    /**
     * Wait for page and document to load fully
     */
    public static void waitForPageLoad() {
        try {
            logger.info("Waiting for JS document ready state to be complete.");
            boolean loaded = false;
            int count = 0;
            while (!loaded && count < 20) {
                String state = getJSExecutor().executeScript("return document.readyState").toString();
                if (state.equals("complete")) {
                    loaded = true;
                } else {
                    Thread.sleep(500);
                    count++;
                }
            }
        } catch (Exception e) {
            logger.warn("Page load verification encountered warning: " + e.getMessage());
        }
    }
}
