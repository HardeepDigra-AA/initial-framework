package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.utilities.ElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginBtn;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        ElementUtils.type(usernameInput, username, "Username Input Field");
    }

    public void enterPassword(String password) {
        ElementUtils.type(passwordInput, password, "Password Input Field");
    }

    public void clickLogin() {
        ElementUtils.click(loginBtn, "Login Button");
    }

    /**
     * Complete login flow
     */
    public void login(String username, String password) {
        logger.info("Logging in with username: " + username);
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Checks if the error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return ElementUtils.isDisplayed(errorMessage, "Login Error Message Container");
    }

    /**
     * Gets the text of the error message
     */
    public String getErrorMessageText() {
        if (isErrorMessageDisplayed()) {
            return ElementUtils.getText(errorMessage, "Login Error Message Text");
        }
        return "";
    }
}
