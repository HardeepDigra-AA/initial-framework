package com.saucedemo.constants;

public final class FrameworkConstants {

    private FrameworkConstants() {}

    public static final String CONFIG_FILE_PATH = "src/test/resources/config/config.properties";
    public static final String EXTENT_REPORT_PATH = "target/ExtentReports/ExtentReport.html";
    public static final String SCREENSHOTS_PATH = "target/screenshots/";
    
    // Explicit/Fluent Waits config
    public static final int IMPLICIT_WAIT_SECONDS = 10;
    public static final int EXPLICIT_WAIT_SECONDS = 15;
    public static final int FLUENT_WAIT_SECONDS = 20;
    public static final int FLUENT_POLLING_MILLISECONDS = 500;
}
