package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * What it does: Represents the /secure page shown after a successful login.
 */
public class SecureAreaPage extends BasePage {

    @FindBy(css = ".flash.success")
    private WebElement successBanner;

    @FindBy(css = "h2")
    private WebElement heading;

    @FindBy(css = "a.button.secondary[href='/logout']")
    private WebElement logoutButton;

    // Using By locators for dynamic re-finding to avoid stale element reference
    private static final By SUCCESS_BANNER_LOCATOR = By.cssSelector(".flash.success");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isPageLoaded() {
        return driver.getCurrentUrl().contains("/secure");
    }

    /** Returns the green "You logged into a secure area!" banner */
    public String getSuccessBannerText() {
        // Re-find element dynamically to prevent stale element reference in parallel execution
        WebElement freshBanner = waitUtils.waitForVisible(SUCCESS_BANNER_LOCATOR);
        return freshBanner.getText().trim();
    }

    public String getHeadingText() {
        return getText(heading);
    }

    /** Clicks Logout and returns the LoginPage */
    public LoginPage clickLogout() {
        click(logoutButton);
        return new LoginPage(driver);
    }
}