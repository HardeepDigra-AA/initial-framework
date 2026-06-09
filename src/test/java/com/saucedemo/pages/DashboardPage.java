package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;

/**
 * DashboardPage class extends HomePage to represent the post-login dashboard view.
 * Reuses all parent methods following OOP concepts of Inheritance.
 */
public class DashboardPage extends HomePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }
}
