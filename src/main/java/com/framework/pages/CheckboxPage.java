package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * What it does: Represents the /checkboxes page. 
 * Lets you check, uncheck, and toggle checkboxes by index.
 * 
 * Default state on page load: checkbox[0] is unchecked, checkbox[1] is checked.
 */
public class CheckboxPage extends BasePage {

    // FindBy that returns a List finds ALL matching elements on the page
    @FindBy(css = "form#checkboxes input[type='checkbox']")
    private List<WebElement> checkboxes;

    @FindBy(css = "h3")
    private WebElement pageHeading;

    public CheckboxPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isPageLoaded() {
        return driver.getCurrentUrl().contains("/checkboxes");
    }

    /** Returns true if the checkbox at the given index (0 or 1) is checked */
    public boolean isCheckboxChecked(int index) {
        validateIndex(index);
        return checkboxes.get(index).isSelected();
    }

    /** Clicks the checkbox — flips its state regardless of what it currently is */
    public void toggleCheckbox(int index) {
        validateIndex(index);
        click(checkboxes.get(index));
    }

    /** Makes sure the checkbox is checked. Does nothing if it is already checked. */
    public void checkCheckbox(int index) {
        validateIndex(index);
        if (!checkboxes.get(index).isSelected()) {
            click(checkboxes.get(index));
        }
    }

    /** Makes sure the checkbox is unchecked. Does nothing if it is already unchecked. */
    public void uncheckCheckbox(int index) {
        validateIndex(index);
        if (checkboxes.get(index).isSelected()) {
            click(checkboxes.get(index));
        }
    }

    public int    getCheckboxCount() { return checkboxes.size(); }
    public String getHeadingText()   { return getText(pageHeading); }

    private void validateIndex(int index) {
        if (index < 0 || index >= checkboxes.size()) {
            throw new IndexOutOfBoundsException(
                "Checkbox index " + index + " is out of range. Total: " + checkboxes.size());
        }
    }
}