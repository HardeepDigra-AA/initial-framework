package com.saucedemo.listeners;

import com.saucedemo.utilities.ExtentReportManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNGListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(TestNGListener.class);

    @Override
    public void onStart(ITestContext context) {
        logger.info("Test Suite Execution Started: " + context.getName());
        ExtentReportManager.initReport();
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Test Suite Execution Finished: " + context.getName());
        ExtentReportManager.flushReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Test Method Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test Method Succeeded: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test Method Failed: " + result.getMethod().getMethodName());
        logger.error("Failure Reason: " + result.getThrowable().getMessage(), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("Test Method Skipped: " + result.getMethod().getMethodName());
    }
}
