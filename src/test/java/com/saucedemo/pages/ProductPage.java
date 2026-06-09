package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.utilities.ElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(ProductPage.class);

    @FindBy(css = ".inventory_details_name.large_size")
    private WebElement productNameText;

    @FindBy(css = ".inventory_details_desc.large_size")
    private WebElement productDescText;

    @FindBy(css = ".inventory_details_price")
    private WebElement productPriceText;

    @FindBy(css = "button[data-test^='add-to-cart']")
    private WebElement addToCartBtn;

    @FindBy(css = "button[data-test^='remove']")
    private WebElement removeBtn;

    @FindBy(id = "back-to-products")
    private WebElement backToProductsBtn;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        logger.info("Retrieving detailed product name.");
        return ElementUtils.getText(productNameText, "Detailed Product Name");
    }

    public String getProductPrice() {
        logger.info("Retrieving detailed product price.");
        return ElementUtils.getText(productPriceText, "Detailed Product Price");
    }

    public void clickAddToCart() {
        logger.info("Adding product to cart from details page.");
        ElementUtils.click(addToCartBtn, "Add to Cart Button (Details Page)");
    }

    public void clickRemove() {
        logger.info("Removing product from cart from details page.");
        ElementUtils.click(removeBtn, "Remove Button (Details Page)");
    }

    public boolean isRemoveButtonDisplayed() {
        return ElementUtils.isDisplayed(removeBtn, "Remove Button (Details Page)");
    }

    public void clickBackToProducts() {
        logger.info("Navigating back to products dashboard.");
        ElementUtils.click(backToProductsBtn, "Back to Products Button");
    }
}
