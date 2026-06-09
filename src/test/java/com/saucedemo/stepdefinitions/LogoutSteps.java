package com.saucedemo.stepdefinitions;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.pages.HomePage;
import com.saucedemo.utilities.ExtentReportManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LogoutSteps {
    private final HomePage homePage = new HomePage(DriverFactory.getDriver());

    @When("User logs out of the application")
    public void userLogsOutOfTheApplication() {
        homePage.logout();
        ExtentReportManager.logInfo("Logged out of the application.");
    }

    @Then("User should be redirected back to the login page")
    public void userShouldBeRedirectedBackToTheLoginPage() {
        String currentUrl = DriverFactory.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.equals("https://www.saucedemo.com/") || currentUrl.contains("index.html"), 
                "User was not redirected back to the login page!");
        ExtentReportManager.logPass("Verified successful redirection back to login page.");
    }
}
