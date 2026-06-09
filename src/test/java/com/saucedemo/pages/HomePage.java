package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.utilities.ElementUtils;
import com.saucedemo.utilities.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class HomePage extends BasePage {
    private static final Logger logger = LogManager.getLogger(HomePage.class);

    @FindBy(css = "span.title")
    private WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartLink;

    @FindBy(className = "shopping_cart_badge")
    private WebElement shoppingCartBadge;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuBtn;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return ElementUtils.isDisplayed(pageTitle, "Products Page Title");
    }

    public String getPageTitleText() {
        return ElementUtils.getText(pageTitle, "Products Page Title");
    }

    /**
     * Clicks on a specific product by name to navigate to its details
     */
    public void clickProductByName(String productName) {
        logger.info("Navigating to product detail page for: " + productName);
        WebElement itemLink = driver.findElement(By.xpath("//div[text()='" + productName + "']/ancestor::a"));
        ElementUtils.click(itemLink, "Product Link: " + productName);
    }

    public void addProductToCart(String productName) {
        logger.info("Adding product to cart: " + productName);
        String attributeName = productName.toLowerCase().replace(" ", "-");
        By addLocator = By.cssSelector("button[data-test='add-to-cart-" + attributeName + "']");
        By removeLocator = By.cssSelector("button[data-test='remove-" + attributeName + "']");
        
        int attempts = 0;
        while (attempts < 3) {
            try {
                List<WebElement> removeElements = driver.findElements(removeLocator);
                if (!removeElements.isEmpty() && removeElements.getFirst().isDisplayed()) {
                    logger.info("Product '" + productName + "' is already in the cart.");
                    return;
                }
                
                WebElement addBtn = driver.findElement(addLocator);
                ElementUtils.click(addBtn, "Add to Cart Button for: " + productName);
                
                for (int i = 0; i < 5; i++) {
                    List<WebElement> removeList = driver.findElements(removeLocator);
                    if (!removeList.isEmpty() && removeList.getFirst().isDisplayed()) {
                        logger.info("Successfully added product: " + productName);
                        return;
                    }
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                logger.warn("Attempt " + (attempts + 1) + " to add product failed: " + e.getMessage());
            }
            attempts++;
        }
        logger.error("Failed to add product to cart after 3 attempts: " + productName);
    }

    /**
     * Removes a product from the cart by its name
     */
    public void removeProductFromCart(String productName) {
        logger.info("Removing product from cart: " + productName);
        String attributeName = productName.toLowerCase().replace(" ", "-");
        By removeLocator = By.cssSelector("button[data-test='remove-" + attributeName + "']");
        By addLocator = By.cssSelector("button[data-test='add-to-cart-" + attributeName + "']");
        
        int attempts = 0;
        while (attempts < 3) {
            try {
                List<WebElement> addElements = driver.findElements(addLocator);
                if (!addElements.isEmpty() && addElements.getFirst().isDisplayed()) {
                    logger.info("Product '" + productName + "' is already removed.");
                    return;
                }
                
                WebElement removeBtn = driver.findElement(removeLocator);
                ElementUtils.click(removeBtn, "Remove Button for: " + productName);
                
                for (int i = 0; i < 5; i++) {
                    List<WebElement> addList = driver.findElements(addLocator);
                    if (!addList.isEmpty() && addList.getFirst().isDisplayed()) {
                        logger.info("Successfully removed product: " + productName);
                        return;
                    }
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                logger.warn("Attempt " + (attempts + 1) + " to remove product failed: " + e.getMessage());
            }
            attempts++;
        }
        logger.error("Failed to remove product from cart after 3 attempts: " + productName);
    }

    /**
     * Gets the number of items in the cart from the badge
     */
    public int getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(By.className("shopping_cart_badge"));
        if (!badges.isEmpty()) {
            String countText = badges.getFirst().getText().trim();
            logger.info("Shopping Cart Badge count retrieved: " + countText);
            return Integer.parseInt(countText);
        }
        logger.info("Shopping Cart Badge count: 0 (not in DOM)");
        return 0;
    }

    /**
     * Clicks on the shopping cart link to navigate to the cart page
     */
    public void clickShoppingCart() {
        int attempts = 0;
        while (attempts < 3) {
            try {
                ElementUtils.click(shoppingCartLink, "Shopping Cart Icon");
                
                // Wait up to 1 second for URL to contain cart.html
                for (int i = 0; i < 5; i++) {
                    if (driver.getCurrentUrl().contains("cart.html")) {
                        logger.info("Successfully navigated to Cart page via click.");
                        return;
                    }
                    Thread.sleep(200);
                }
                logger.warn("Standard click on Shopping Cart Icon did not navigate. Retrying via JS click.");
                com.saucedemo.utilities.JavaScriptUtils.clickElementByJS(shoppingCartLink);
            } catch (Exception e) {
                logger.warn("Attempt " + (attempts + 1) + " to click shopping cart failed: " + e.getMessage());
                com.saucedemo.utilities.JavaScriptUtils.clickElementByJS(shoppingCartLink);
            }
            attempts++;
        }
    }

    /**
     * Selects sorting option in products page
     */
    public void selectSortOption(String visibleText) {
        logger.info("Sorting products by: " + visibleText);
        WaitUtils.waitUntilVisible(sortDropdown);
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(visibleText);
    }

    /**
     * Performs logout via sidebar menu
     */
    public void logout() {
        logger.info("Performing logout flow.");
        try {
            ElementUtils.click(menuBtn, "Burger Menu Button");
        } catch (Exception e) {
            logger.warn("Standard click on Burger Menu Button failed, attempting JS click.");
            com.saucedemo.utilities.JavaScriptUtils.clickElementByJS(menuBtn);
        }
        
        try {
            Thread.sleep(500); // Wait a short moment for menu animation
        } catch (InterruptedException ignored) {}

        try {
            WaitUtils.waitUntilClickable(logoutLink);
            ElementUtils.click(logoutLink, "Logout Sidebar Link");
        } catch (Exception e) {
            logger.warn("Standard click on Logout Sidebar Link failed, attempting JS click.");
            com.saucedemo.utilities.JavaScriptUtils.clickElementByJS(logoutLink);
        }
    }

    /**
     * Retrieves all product names displayed on the dashboard
     */
    public List<String> getProductNames() {
        logger.info("Extracting product names list.");
        List<WebElement> nameElements = driver.findElements(By.className("inventory_item_name"));
        return nameElements.stream().map(WebElement::getText).toList();
    }

    /**
     * Retrieves all product prices displayed on the dashboard
     */
    public List<Double> getProductPrices() {
        logger.info("Extracting product prices list.");
        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
        return priceElements.stream().map(el -> {
            String cleanPrice = el.getText().replace("$", "").trim();
            return Double.parseDouble(cleanPrice);
        }).toList();
    }
}
