package com.saucedemo.utilities;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.constants.FrameworkConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private static final Logger logger = LogManager.getLogger(WaitUtils.class);

    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT_SECONDS));
    }

    private static FluentWait<WebDriver> getFluentWait() {
        return new FluentWait<>(DriverFactory.getDriver())
                .withTimeout(Duration.ofSeconds(FrameworkConstants.FLUENT_WAIT_SECONDS))
                .pollingEvery(Duration.ofMillis(FrameworkConstants.FLUENT_POLLING_MILLISECONDS))
                .ignoring(NoSuchElementException.class);
    }

    /**
     * Wait until element is visible (Explicit Wait)
     */
    public static WebElement waitUntilVisible(WebElement element) {
        logger.debug("Waiting for element to be visible: " + element.toString());
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait until element is visible by locator (Explicit Wait)
     */
    public static WebElement waitUntilVisible(By locator) {
        logger.debug("Waiting for locator to be visible: " + locator.toString());
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait until element is present in the DOM by locator (Explicit Wait)
     */
    public static WebElement waitUntilPresent(By locator) {
        logger.debug("Waiting for locator to be present in DOM: " + locator.toString());
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Wait until text is present in element located by locator (Explicit Wait)
     */
    public static boolean waitUntilTextToBePresent(By locator, String text) {
        logger.debug("Waiting for text '" + text + "' in locator: " + locator.toString());
        return getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    /**
     * Wait until element is clickable (Explicit Wait)
     */
    public static WebElement waitUntilClickable(WebElement element) {
        logger.debug("Waiting for element to be clickable: " + element.toString());
        return getWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait until element is clickable by locator (Explicit Wait)
     */
    public static WebElement waitUntilClickable(By locator) {
        logger.debug("Waiting for locator to be clickable: " + locator.toString());
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Fluent Wait for element visibility
     */
    public static WebElement fluentWaitUntilVisible(WebElement element) {
        logger.debug("Fluent waiting for element visibility: " + element.toString());
        return getFluentWait().until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait until page URL contains a fractional string
     */
    public static boolean waitUntilUrlContains(String fraction) {
        logger.debug("Waiting for URL to contain: " + fraction);
        return getWait().until(ExpectedConditions.urlContains(fraction));
    }

    /**
     * Wait until text is present in element
     */
    public static boolean waitUntilTextToBePresent(WebElement element, String text) {
        logger.debug("Waiting for text '" + text + "' to be present in element: " + element.toString());
        return getWait().until(ExpectedConditions.textToBePresentInElement(element, text));
    }
}
