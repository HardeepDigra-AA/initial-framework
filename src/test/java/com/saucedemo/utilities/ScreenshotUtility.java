package com.saucedemo.utilities;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.constants.FrameworkConstants;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtility {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtility.class);

    /**
     * Captures a standard screenshot of the browser window and saves it to target/screenshots
     * @return absolute path of the saved screenshot
     */
    public static String captureScreenshot(String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());
        String fileName = testName + "_" + timestamp + ".png";
        String targetPath = FrameworkConstants.SCREENSHOTS_PATH + fileName;
        
        File directory = new File(FrameworkConstants.SCREENSHOTS_PATH);
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            logger.debug("Screenshots directory created: " + created);
        }

        try {
            TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(targetPath);
            FileUtils.copyFile(source, destination);
            logger.info("Screenshot captured and saved at: " + destination.getAbsolutePath());
            return destination.getAbsolutePath();
        } catch (IOException e) {
            logger.error("Failed to capture screenshot for test: " + testName, e);
            return "";
        }
    }

    /**
     * Captures screenshot with custom element highlighting
     * @return absolute path of the saved screenshot
     */
    public static String captureScreenshotWithHighlight(String testName, WebElement element) {
        logger.info("Highlighting element and taking screenshot.");
        ElementUtils.highlightElementPersistent(element);
        String path = captureScreenshot(testName);
        // Clean highlight style back
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) DriverFactory.getDriver();
            js.executeScript("arguments[0].removeAttribute('style');", element);
        } catch (Exception e) {
            logger.warn("Could not clear highlight styling: " + e.getMessage());
        }
        return path;
    }

    /**
     * Converts a screenshot at path to Base64 String format
     */
    public static String getBase64Screenshot() {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
            return ts.getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            logger.error("Failed to convert screenshot to Base64: " + e.getMessage());
            return "";
        }
    }
}
