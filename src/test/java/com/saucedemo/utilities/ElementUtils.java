package com.saucedemo.utilities;

import com.saucedemo.base.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ElementUtils {
    private static final Logger logger = LogManager.getLogger(ElementUtils.class);

    /**
     * Highlights the element temporarily with a bright yellow background and solid red border
     */
    public static void highlightElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
            // Store the original style to restore it later
            String originalStyle = element.getAttribute("style");
            js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 3px solid red;');", element);
            
            // Short pause to visualize highlight before taking screenshot or action
            Thread.sleep(250);
            
            // Restore original style
            js.executeScript("arguments[0].setAttribute('style', arguments[1]);", element, originalStyle);
        } catch (Exception e) {
            logger.warn("Could not highlight element due to: " + e.getMessage());
        }
    }

    /**
     * Highlights an element persistently for screenshot capture
     */
    public static void highlightElementPersistent(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
            js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 3px solid red;');", element);
        } catch (Exception e) {
            logger.warn("Could not highlight element persistently: " + e.getMessage());
        }
    }

    /**
     * Waits for the element to settle (stop moving/scrolling) by checking its position coordinates.
     * Essential for stable headless browser clicks.
     */
    private static void waitForElementToSettle(WebElement element) {
        try {
            org.openqa.selenium.Point p1;
            org.openqa.selenium.Point p2;
            int attempts = 0;
            do {
                p1 = element.getLocation();
                Thread.sleep(50);
                p2 = element.getLocation();
                attempts++;
            } while (!p1.equals(p2) && attempts < 10);
        } catch (Exception ignored) {}
    }

    public static void click(WebElement element, String elementName) {
        logger.info("Clicking on element: " + elementName);
        
        // 1. Scroll to the element first
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) DriverFactory.getDriver();
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            waitForElementToSettle(element);
        } catch (Exception e) {
            logger.warn("Failed to scroll to element '" + elementName + "': " + e.getMessage());
        }
        
        // 2. Check visibility of the element before clicking
        boolean isVisible = false;
        try {
            WaitUtils.waitUntilVisible(element);
            isVisible = element.isDisplayed();
        } catch (Exception e) {
            logger.error("Visibility check failed for '" + elementName + "': " + e.getMessage());
        }
        
        if (!isVisible) {
            String errorMsg = "Element '" + elementName + "' is not visible on the screen! Failing fast to prevent cascading failures.";
            logger.error(errorMsg);
            org.testng.Assert.fail(errorMsg);
        }
        
        // 3. Wait for clickability and click
        WaitUtils.waitUntilClickable(element);
        try {
            element.click();
        } catch (Exception e) {
            logger.warn("Standard click on " + elementName + " failed due to: " + e.getMessage() + ". Retrying via JS click.");
            try {
                org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) DriverFactory.getDriver();
                js.executeScript("arguments[0].click();", element);
            } catch (Exception ex) {
                logger.error("JS click also failed on " + elementName + ": " + ex.getMessage(), ex);
                throw e; // Rethrow original exception
            }
        }
    }

    /**
     * Reusable action: Type text into an element safely after waiting and clearing
     */
    public static void type(WebElement element, String value, String elementName) {
        logger.info("Typing '" + value + "' into: " + elementName);
        WaitUtils.waitUntilVisible(element);
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) DriverFactory.getDriver();
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            Thread.sleep(100); // Tiny pause for scrolling stability
        } catch (Exception ignored) {}
        element.clear();
        element.sendKeys(value);
    }

    /**
     * Reusable action: Get text from an element after waiting
     */
    public static String getText(WebElement element, String elementName) {
        logger.info("Getting text from element: " + elementName);
        WaitUtils.waitUntilVisible(element);
        String text = element.getText();
        logger.debug("Text retrieved: " + text);
        return text;
    }

    /**
     * Checks if the element is displayed on the page
     */
    public static boolean isDisplayed(WebElement element, String elementName) {
        try {
            WaitUtils.waitUntilVisible(element);
            boolean isDisp = element.isDisplayed();
            logger.info("Element '" + elementName + "' is displayed: " + isDisp);
            return isDisp;
        } catch (Exception e) {
            logger.warn("Element '" + elementName + "' is not displayed. Error: " + e.getMessage());
            return false;
        }
    }
}
