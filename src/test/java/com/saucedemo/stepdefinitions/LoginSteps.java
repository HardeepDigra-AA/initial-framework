package com.saucedemo.stepdefinitions;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.config.ConfigReader;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.HomePage;
import com.saucedemo.utilities.ExtentReportManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private final HomePage homePage = new HomePage(DriverFactory.getDriver());

    @Given("User is on the SauceDemo login page")
    public void userIsOnSauceDemoLoginPage() {
        String url = ConfigReader.getProperty("url");
        DriverFactory.getDriver().get(url);
        ExtentReportManager.logInfo("Navigated to URL: " + url);
    }

    @When("User enters username {string} and password {string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        ExtentReportManager.logInfo("Entered credentials: username=" + username);
    }

    @And("User clicks the login button")
    public void userClicksLoginButton() {
        loginPage.clickLogin();
        ExtentReportManager.logInfo("Clicked on Login Button");
    }

    @Then("User should be redirected to the {string} dashboard page")
    public void userShouldBeRedirectedToDashboardPage(String expectedTitle) {
        Assert.assertTrue(homePage.isPageLoaded(), "Products Page was not loaded successfully!");
        String actualTitleText = homePage.getPageTitleText();
        Assert.assertEquals(actualTitleText, expectedTitle, "Products page header title mismatch!");
        ExtentReportManager.logPass("Successfully navigated to " + expectedTitle + " Page.");
    }

    @Then("User should see error message containing {string}")
    public void userShouldSeeErrorMessageContaining(String expectedError) {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message was not displayed!");
        String actualError = loginPage.getErrorMessageText();
        Assert.assertTrue(actualError.contains(expectedError), 
                "Error message mismatch! Expected: '" + expectedError + "', Actual: '" + actualError + "'");
        ExtentReportManager.logPass("Verified error message containing: " + expectedError);
    }

    @Given("User is logged in as standard user")
    public void userIsLoggedInAsStandardUser() {
        loginPage.login(ConfigReader.getProperty("valid.username"), ConfigReader.getProperty("valid.password"));
        Assert.assertTrue(homePage.isPageLoaded(), "Login failed for standard user!");
        ExtentReportManager.logInfo("Standard user logged in successfully.");
    }
}
