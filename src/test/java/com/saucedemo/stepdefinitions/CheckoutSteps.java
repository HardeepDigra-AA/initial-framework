package com.saucedemo.stepdefinitions;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.utilities.ExtentReportManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CheckoutSteps {
    private final CartPage cartPage = new CartPage(DriverFactory.getDriver());
    private final CheckoutPage checkoutPage = new CheckoutPage(DriverFactory.getDriver());

    @And("User clicks checkout on the cart page")
    public void userClicksCheckoutOnTheCartPage() {
        cartPage.clickCheckout();
        Assert.assertTrue(checkoutPage.isPageLoaded(), "Checkout Step One page was not loaded successfully!");
        ExtentReportManager.logInfo("Clicked on checkout button from cart page.");
    }

    @And("User enters checkout information {string} {string} {string} and clicks continue")
    public void userEntersCheckoutInformationAndClicksContinue(String firstName, String lastName, String zipCode) {
        checkoutPage.enterCheckoutInformation(firstName, lastName, zipCode);
        checkoutPage.clickContinue();
        ExtentReportManager.logInfo("Entered user checkout info: " + firstName + " " + lastName + ", ZIP: " + zipCode);
    }

    @Then("User should be on step two checkout overview page")
    public void userShouldBeOnStepTwoCheckoutOverviewPage() {
        boolean urlLoaded = com.saucedemo.utilities.WaitUtils.waitUntilUrlContains("checkout-step-two");
        Assert.assertTrue(urlLoaded, "Not on step two checkout overview page (URL transition failed)!");
        ExtentReportManager.logPass("Verified checkout overview page loaded successfully.");
    }

    @And("Checkout summary items total should contain {string}")
    public void checkoutSummaryItemsTotalShouldContain(String expectedTotal) {
        String actualTotal = checkoutPage.getItemTotal();
        Assert.assertTrue(actualTotal.contains(expectedTotal), 
                "Item total mismatch! Expected subtotal to contain: " + expectedTotal + ", Actual: " + actualTotal);
        ExtentReportManager.logPass("Verified checkout item total contains: " + expectedTotal);
    }

    @When("User clicks checkout finish button")
    public void userClicksCheckoutFinishButton() {
        checkoutPage.clickFinish();
        ExtentReportManager.logInfo("Clicked on checkout finish button.");
    }

    @Then("Checkout completion screen should display {string}")
    public void checkoutCompletionScreenShouldDisplay(String expectedHeader) {
        Assert.assertTrue(checkoutPage.isOrderCompleted(), "Order complete screen not displayed!");
        String actualHeader = checkoutPage.getCompleteHeaderText();
        Assert.assertEquals(actualHeader, expectedHeader, "Completion header mismatch!");
        ExtentReportManager.logPass("Verified completion message: " + expectedHeader);
    }

    @Then("Checkout step one should display error message {string}")
    public void checkoutStepOneShouldDisplayErrorMessage(String expectedError) {
        Assert.assertTrue(checkoutPage.isErrorMessageDisplayed(), "Error message was not displayed!");
        String actualError = checkoutPage.getErrorMessageText();
        Assert.assertTrue(actualError.contains(expectedError), 
                "Error mismatch! Expected: '" + expectedError + "', Actual: '" + actualError + "'");
        ExtentReportManager.logPass("Verified checkout step one error message: " + expectedError);
    }
}
