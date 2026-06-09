package com.saucedemo.stepdefinitions;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.config.ConfigReader;
import com.saucedemo.utilities.ExtentReportManager;
import com.saucedemo.utilities.ScreenshotUtility;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        logger.info("=========================================================================");
        logger.info("Starting Cucumber Scenario Execution: " + scenario.getName());
        logger.info("=========================================================================");
        
        // Start Extent Test
        ExtentReportManager.startTest(scenario.getName());
        
        // Load browser and config
        String browser = System.getProperty("browser");
        if (browser == null) {
            browser = ConfigReader.getProperty("browser");
        }
        
        DriverFactory.initDriver(browser);
        ExtentReportManager.logInfo("Browser '" + browser + "' launched successfully on Thread ID: " + Thread.currentThread().threadId());
    }

    @After
    public void tearDown(Scenario scenario) {
        logger.info("Scenario Completed. Status: " + scenario.getStatus());
        
        if (scenario.isFailed()) {
            logger.error("Scenario failed! Capturing screenshot.");
            try {
                String base64Screenshot = ScreenshotUtility.getBase64Screenshot();
                if (!base64Screenshot.isEmpty()) {
                    ExtentReportManager.logFail("Scenario FAILED. Screen capture attached.");
                } else {
                    ExtentReportManager.logFail("Scenario FAILED. Screenshot capture failed.");
                }
            } catch (Exception e) {
                logger.error("Failed to capture and attach error screenshot: " + e.getMessage(), e);
            }
        } else {
            ExtentReportManager.logPass("Scenario PASSED successfully.");
        }

        DriverFactory.quitDriver();
        logger.info("=========================================================================");
        logger.info("Finished Cucumber Scenario: " + scenario.getName());
        logger.info("=========================================================================");
    }
}
