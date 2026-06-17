package com.framework.pages;

import com.framework.base.BasePage;
import com.framework.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * What it does: Represents the home page of the-internet.herokuapp.com. 
 * Has methods to navigate to other pages by clicking links.
 * 
 * Page Object for https://the-internet.herokuapp.com (the home page).
 *
 * @FindBy tells Selenium where to find each element on the page.
 * The fields are private (Encapsulation) — tests never touch them directly.
 * Tests call the public methods like navigateToLogin() instead.
 */
public class HomePage extends BasePage {

    @FindBy(css = "h1.heading")
    private WebElement heading;

    @FindBy(linkText = "Form Authentication")
    private WebElement formAuthLink;

    @FindBy(linkText = "Checkboxes")
    private WebElement checkboxesLink;

    @FindBy(linkText = "Dropdown")
    private WebElement dropdownLink;

    public HomePage(WebDriver driver) {
        super(driver); // calls BasePage constructor which sets up PageFactory
    }

    @Override
    public boolean isPageLoaded() {
        String url  = driver.getCurrentUrl();
        String base = ConfigReader.getInstance().getBaseUrl();
        return url.equals(base) || url.equals(base + "/");
    }

    public String getHeadingText() {
        return getText(heading);
    }

    /** Clicks "Form Authentication" and returns the LoginPage */
    public LoginPage navigateToLogin() {
        click(formAuthLink);
        return new LoginPage(driver);
    }

    /** Clicks "Checkboxes" and returns the CheckboxPage */
    public CheckboxPage navigateToCheckboxes() {
        click(checkboxesLink);
        return new CheckboxPage(driver);
    }

    /** Clicks "Dropdown" and returns the DropdownPage */
    public DropdownPage navigateToDropdown() {
        click(dropdownLink);
        return new DropdownPage(driver);
    }
}