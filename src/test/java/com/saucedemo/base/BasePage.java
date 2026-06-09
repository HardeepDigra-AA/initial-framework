package com.saucedemo.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
    protected WebDriver driver;
    private static final Logger logger = LogManager.getLogger(BasePage.class);

    /**
     * Base Page constructor initializes the page objects using PageFactory
     */
    public BasePage(WebDriver driver) {
        if (driver == null) {
            logger.error("WebDriver instance passed to BasePage is null!");
            throw new IllegalArgumentException("Driver must not be null");
        }
        this.driver = driver;
        PageFactory.initElements(driver, this);
        logger.debug("PageFactory initialized successfully for: " + this.getClass().getName());
    }

    /**
     * Retrieve current page URL
     */
    public String getPageUrl() {
        String currentUrl = driver.getCurrentUrl();
        logger.info("Current Page URL: " + currentUrl);
        return currentUrl;
    }

    /**
     * Retrieve current page Title
     */
    public String getPageTitle() {
        String title = driver.getTitle();
        logger.info("Current Page Title: " + title);
        return title;
    }
}
