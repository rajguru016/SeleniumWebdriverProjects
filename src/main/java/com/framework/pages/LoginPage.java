package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * What it does: Represents the /login page. Has methods to enter credentials 
 * and submit the login form.
 * 
 * Valid credentials for this site: 
 * username = tomsmith | password = SuperSecretPassword!
 */
public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    // Using By locators for dynamic re-finding to avoid stale element reference
    private static final By USERNAME_LOCATOR  = By.id("username");
    private static final By PASSWORD_LOCATOR  = By.id("password");
    private static final By SUBMIT_LOCATOR    = By.cssSelector("button[type='submit']");
    private static final By SUCCESS_LOCATOR   = By.cssSelector(".flash.success");
    private static final By ERROR_LOCATOR     = By.cssSelector(".flash.error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isPageLoaded() {
        return driver.getCurrentUrl().contains("/login");
    }

    /**
     * Types the username. Returns "this" so you can chain calls:
     *   loginPage.enterUsername("tom").enterPassword("pass").clickLogin();
     */
    public LoginPage enterUsername(String username) {
        // Re-find element dynamically to prevent stale element reference in parallel execution
        WebElement freshUsernameField = waitUtils.waitForVisible(USERNAME_LOCATOR);
        freshUsernameField.clear();
        freshUsernameField.sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        // Re-find element dynamically to prevent stale element reference in parallel execution
        WebElement freshPasswordField = waitUtils.waitForVisible(PASSWORD_LOCATOR);
        freshPasswordField.clear();
        freshPasswordField.sendKeys(password);
        return this;
    }

    public void clickLogin() {
        // Re-find element dynamically to prevent stale element reference in parallel execution
        WebElement freshLoginButton = waitUtils.waitForClickable(SUBMIT_LOCATOR);
        freshLoginButton.click();
    }

    /**
     * One-line convenience method: fills both fields and clicks login.
     */
    public void login(String username, String password) {
        enterUsername(username)
            .enterPassword(password);
        clickLogin();
    }

    /** Returns the green success message text after a successful login */
    public String getSuccessMessage() {
        return getText(waitUtils.waitForVisible(SUCCESS_LOCATOR));
    }

    /** Returns the red error message text after a failed login */
    public String getErrorMessage() {
        return getText(waitUtils.waitForVisible(ERROR_LOCATOR));
    }

    /** Returns true if the success flash message is visible within 5 seconds */
    public boolean isSuccessMessageDisplayed() {
        try {
            return waitUtils.waitForVisible(SUCCESS_LOCATOR, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns true if the error flash message is visible within 5 seconds */
    public boolean isErrorMessageDisplayed() {
        try {
            return waitUtils.waitForVisible(ERROR_LOCATOR, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}