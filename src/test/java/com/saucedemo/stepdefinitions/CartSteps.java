package com.saucedemo.stepdefinitions;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.pages.HomePage;
import com.saucedemo.pages.CartPage;
import com.saucedemo.utilities.ExtentReportManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CartSteps {
    private final HomePage homePage = new HomePage(DriverFactory.getDriver());
    private final CartPage cartPage = new CartPage(DriverFactory.getDriver());

    @When("User adds product {string} to the cart")
    public void userAddsProductToTheCart(String productName) {
        homePage.addProductToCart(productName);
        ExtentReportManager.logInfo("Product '" + productName + "' added to cart.");
    }

    @Then("Shopping cart badge count should be {int}")
    public void shoppingCartBadgeCountShouldBe(int expectedCount) {
        if (expectedCount > 0) {
            try {
                org.openqa.selenium.By badgeLocator = org.openqa.selenium.By.className("shopping_cart_badge");
                com.saucedemo.utilities.WaitUtils.waitUntilPresent(badgeLocator);
                com.saucedemo.utilities.WaitUtils.waitUntilTextToBePresent(badgeLocator, String.valueOf(expectedCount));
            } catch (Exception e) {
                // Ignore wait timeout and let assertion fail naturally
            }
        } else {
            try {
                Thread.sleep(500); // Small stability sleep for disappearing badge
            } catch (InterruptedException ignored) {}
        }
        int actualCount = homePage.getCartBadgeCount();
        Assert.assertEquals(actualCount, expectedCount, "Cart badge item count mismatch!");
        ExtentReportManager.logPass("Verified shopping cart badge count is: " + expectedCount);
    }

    @And("User clicks on shopping cart icon")
    public void userClicksOnShoppingCartIcon() {
        homePage.clickShoppingCart();
        Assert.assertTrue(cartPage.isPageLoaded(), "Cart page was not loaded!");
        ExtentReportManager.logInfo("Navigated to Shopping Cart Page.");
    }

    @Then("User should see {string} in the basket")
    public void userShouldSeeInTheBasket(String productName) {
        Assert.assertTrue(cartPage.isProductInCart(productName), 
                "Product '" + productName + "' is not present in checkout basket!");
        ExtentReportManager.logPass("Verified product present in cart: " + productName);
    }

    @When("User removes product {string} from the products page")
    public void userRemovesProductFromTheProductsPage(String productName) {
        homePage.removeProductFromCart(productName);
        ExtentReportManager.logInfo("Removed product '" + productName + "' from the Products page.");
    }

    @And("User removes product {string} from the cart page")
    public void userRemovesProductFromTheCartPage(String productName) {
        cartPage.removeProductFromCart(productName);
        ExtentReportManager.logInfo("Removed product '" + productName + "' from the Cart page.");
    }
}
