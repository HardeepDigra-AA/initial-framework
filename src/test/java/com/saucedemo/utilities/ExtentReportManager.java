package com.saucedemo.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.saucedemo.constants.FrameworkConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;

public class ExtentReportManager {
    private static final Logger logger = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    /**
     * Initializes ExtentReports. Configures look and feel of the HTML report.
     */
    public static synchronized ExtentReports initReport() {
        if (extent == null) {
            logger.info("Initializing Extent Reports...");
            File reportDir = new File("target/ExtentReports");
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }

            extent = new ExtentReports();
            ExtentSparkReporter spark = new ExtentSparkReporter(FrameworkConstants.EXTENT_REPORT_PATH);
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("SauceDemo Automation Execution Report");
            spark.config().setReportName("BDD Framework Execution Results");
            
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", "SauceDemo");
            extent.setSystemInfo("Operating System", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Execution Environment", "Local / CI");
        }
        return extent;
    }

    /**
     * Creates a test node in Extent Report for a given scenario name.
     */
    public static synchronized void startTest(String testName) {
        ExtentTest test = initReport().createTest(testName);
        extentTest.set(test);
        logger.info("Extent Test Node started for: " + testName);
    }

    public static synchronized ExtentTest getTest() {
        return extentTest.get();
    }

    /**
     * Logs informational step in Extent Report.
     */
    public static void logInfo(String message) {
        if (getTest() != null) {
            getTest().info(message);
        }
        logger.info("[ExtentReport] " + message);
    }

    /**
     * Logs successful step in Extent Report.
     */
    public static void logPass(String message) {
        if (getTest() != null) {
            getTest().pass(message);
        }
        logger.info("[ExtentReport PASS] " + message);
    }

    /**
     * Logs step failure in Extent Report and attaches Base64 screenshot.
     */
    public static void logFail(String message) {
        if (getTest() != null) {
            String base64 = ScreenshotUtility.getBase64Screenshot();
            if (!base64.isEmpty()) {
                getTest().fail(message, MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
            } else {
                getTest().fail(message);
            }
        }
        logger.error("[ExtentReport FAIL] " + message);
    }

    /**
     * Flushes the extent report, committing all runs to disk.
     */
    public static synchronized void flushReport() {
        if (extent != null) {
            logger.info("Flushing Extent Reports to disk...");
            extent.flush();
        }
    }
}
