package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.utilities.ElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(CheckoutPage.class);

    // ==========================================
    // Locators for Step One: User Information
    // ==========================================
    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;

    @FindBy(id = "continue")
    private WebElement continueBtn;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    // ==========================================
    // Locators for Step Two: Overview
    // ==========================================
    @FindBy(className = "summary_subtotal_label")
    private WebElement itemTotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishBtn;

    // ==========================================
    // Locators for Step Three: Complete
    // ==========================================
    @FindBy(className = "complete-header")
    private WebElement completeHeader;

    @FindBy(className = "complete-text")
    private WebElement completeText;

    @FindBy(id = "back-to-products")
    private WebElement backHomeBtn;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        try {
            return com.saucedemo.utilities.WaitUtils.waitUntilUrlContains("checkout-step-one");
        } catch (Exception e) {
            return false;
        }
    }

    // ==========================================
    // Step One Actions
    // ==========================================
    public void enterCheckoutInformation(String firstName, String lastName, String zipCode) {
        logger.info("Entering checkout information: " + firstName + " " + lastName + ", Zip: " + zipCode);
        ElementUtils.type(firstNameInput, firstName, "First Name Field");
        ElementUtils.type(lastNameInput, lastName, "Last Name Field");
        ElementUtils.type(postalCodeInput, zipCode, "Postal Code Field");
    }

    public void clickContinue() {
        ElementUtils.click(continueBtn, "Continue Checkout Button");
    }

    public boolean isErrorMessageDisplayed() {
        return ElementUtils.isDisplayed(errorMessage, "Checkout Information Error Message");
    }

    public String getErrorMessageText() {
        return ElementUtils.getText(errorMessage, "Checkout Information Error Text");
    }

    // ==========================================
    // Step Two Actions
    // ==========================================
    public String getItemTotal() {
        return ElementUtils.getText(itemTotalLabel, "Item Subtotal");
    }

    public String getTax() {
        return ElementUtils.getText(taxLabel, "Tax Price");
    }

    public String getTotal() {
        return ElementUtils.getText(totalLabel, "Grand Total Price");
    }

    public void clickFinish() {
        ElementUtils.click(finishBtn, "Finish Checkout Button");
    }

    // ==========================================
    // Step Three Actions
    // ==========================================
    public boolean isOrderCompleted() {
        return ElementUtils.isDisplayed(completeHeader, "Order Complete Header");
    }

    public String getCompleteHeaderText() {
        return ElementUtils.getText(completeHeader, "Complete Header Text");
    }

    public void clickBackHome() {
        ElementUtils.click(backHomeBtn, "Back Home Button");
    }
}
