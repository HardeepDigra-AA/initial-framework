package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.utilities.ElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(CartPage.class);

    @FindBy(css = "span.title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartItemNames;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingBtn;

    @FindBy(id = "checkout")
    private WebElement checkoutBtn;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        try {
            return com.saucedemo.utilities.WaitUtils.waitUntilTextToBePresent(pageTitle, "Your Cart");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if a product exists in the cart by name
     */
    public boolean isProductInCart(String productName) {
        logger.info("Verifying if product is in cart: " + productName);
        for (WebElement item : cartItemNames) {
            if (item.getText().equals(productName)) {
                logger.info("Found product in cart: " + productName);
                return true;
            }
        }
        logger.warn("Product NOT found in cart: " + productName);
        return false;
    }

    /**
     * Removes a product from within the cart page by its name
     */
    public void removeProductFromCart(String productName) {
        logger.info("Removing product from cart page: " + productName);
        String attributeName = productName.toLowerCase().replace(" ", "-");
        By removeLocator = By.cssSelector("button[data-test='remove-" + attributeName + "']");
        
        int attempts = 0;
        while (attempts < 3) {
            try {
                List<WebElement> removeElements = driver.findElements(removeLocator);
                if (removeElements.isEmpty()) {
                    logger.info("Product '" + productName + "' has been removed from Cart page.");
                    return;
                }
                
                WebElement removeBtn = removeElements.getFirst();
                ElementUtils.click(removeBtn, "Remove Button inside Cart for: " + productName);
                
                for (int i = 0; i < 5; i++) {
                    if (driver.findElements(removeLocator).isEmpty()) {
                        logger.info("Successfully removed product from Cart page: " + productName);
                        return;
                    }
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                logger.warn("Attempt " + (attempts + 1) + " to remove product from Cart page failed: " + e.getMessage());
            }
            attempts++;
        }
        logger.error("Failed to remove product from Cart page after 3 attempts: " + productName);
    }

    public void clickContinueShopping() {
        ElementUtils.click(continueShoppingBtn, "Continue Shopping Button");
    }

    public void clickCheckout() {
        int attempts = 0;
        while (attempts < 3) {
            try {
                ElementUtils.click(checkoutBtn, "Checkout Button");
                
                // Wait up to 1 second for URL to contain checkout-step-one
                for (int i = 0; i < 5; i++) {
                    if (driver.getCurrentUrl().contains("checkout-step-one")) {
                        logger.info("Successfully navigated to Checkout Step One page.");
                        return;
                    }
                    Thread.sleep(200);
                }
                logger.warn("Standard click on Checkout Button did not navigate. Retrying via JS click.");
                com.saucedemo.utilities.JavaScriptUtils.clickElementByJS(checkoutBtn);
            } catch (Exception e) {
                logger.warn("Attempt " + (attempts + 1) + " to click checkout failed: " + e.getMessage());
                com.saucedemo.utilities.JavaScriptUtils.clickElementByJS(checkoutBtn);
            }
            attempts++;
        }
    }
}
