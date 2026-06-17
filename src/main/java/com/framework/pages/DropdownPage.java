package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/**
 * What it does: Represents the /dropdown page. 
 * Has methods to select an option three different ways.
 */
public class DropdownPage extends BasePage {

    @FindBy(id = "dropdown")
    private WebElement dropdown;

    @FindBy(css = "h3")
    private WebElement pageHeading;

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isPageLoaded() {
        return driver.getCurrentUrl().contains("/dropdown");
    }

    /** Select by the text shown in the dropdown, e.g. "Option 1" */
    public void selectByVisibleText(String text) {
        selectByVisibleText(dropdown, text); // calls BasePage helper
    }

    /** Select by the HTML value attribute, e.g. "1" */
    public void selectByValue(String value) {
        waitUtils.waitForVisible(dropdown);
        new Select(dropdown).selectByValue(value);
    }

    /** Select by position in the list (0 = first item) */
    public void selectByIndex(int index) {
        waitUtils.waitForVisible(dropdown);
        new Select(dropdown).selectByIndex(index);
    }

    /** Returns the text of the currently selected option */
    public String getSelectedOptionText() {
        return getSelectedOption(dropdown); // calls BasePage helper
    }

    public String getHeadingText() {
        return getText(pageHeading);
    }
}