package com.saucedemo.base;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

public class DriverFactory {
    private static final Logger logger = LogManager.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    /**
     * Initializes the thread-safe WebDriver instance based on browser type.
     * Supports Chrome and Edge.
     */
    public static synchronized WebDriver initDriver(String browser) {
        logger.info("Initializing WebDriver for browser: " + browser);
        WebDriver driver;

        if (browser == null || browser.trim().isEmpty()) {
            logger.warn("No browser specified! Defaulting to Chrome.");
            browser = "chrome";
        }

        // Read headless configuration dynamically (system property overrides config.properties)
        String headlessSysProp = System.getProperty("headless");
        boolean isHeadless = (headlessSysProp != null) 
                ? Boolean.parseBoolean(headlessSysProp) 
                : Boolean.parseBoolean(com.saucedemo.config.ConfigReader.getProperty("browser.headless"));
        
        logger.info("Browser execution mode - Headless: " + isHeadless);

        switch (browser.toLowerCase().trim()) {
            case "chrome" -> {

                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-notifications");
                options.addArguments("--remote-allow-origins=*");
                if (isHeadless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--window-size=1920,1080");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--disable-gpu");
                }
                driver = new ChromeDriver(options);
            }
            case "edge" -> {

                EdgeOptions options = new EdgeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-notifications");
                if (isHeadless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--window-size=1920,1080");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--disable-gpu");
                }
                driver = new EdgeDriver(options);
            }
            default -> {
                logger.error("Browser '" + browser + "' is not supported. Launching Chrome as fallback.");

                driver = new ChromeDriver();
            }
        }

        tlDriver.set(driver);
        getDriver().manage().deleteAllCookies();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        
        logger.info("WebDriver initialized successfully on thread ID: " + Thread.currentThread().threadId());
        return getDriver();
    }

    /**
     * Retrieves the thread-local WebDriver instance.
     */
    public static synchronized WebDriver getDriver() {
        return tlDriver.get();
    }

    /**
     * Quits the current WebDriver and removes it from the ThreadLocal map.
     */
    public static synchronized void quitDriver() {
        if (getDriver() != null) {
            try {
                logger.info("Tearing down WebDriver on thread ID: " + Thread.currentThread().threadId());
                getDriver().quit();
            } catch (Exception e) {
                logger.error("Error encountered while quitting the WebDriver", e);
            } finally {
                tlDriver.remove();
            }
        }
    }
}
