package com.framework.base;

import com.framework.interfaces.IPage;
import com.framework.utils.WaitUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/**
 * 
 * What it does: The parent class for all page classes. It cannot be created 
 * directly. It contains shared methods like click(), type(), getText() that 
 * every page needs. Each page class extends this and inherits all those 
 * helpers automatically.
 * 
 * Java principles: Abstraction, Inheritance, Encapsulation, Polymorphism
 * 
 * Abstract base class for all Page Objects.
 *
 * Abstract means: you cannot do "new BasePage(driver)" — it is incomplete by itself.
 * Concrete pages (LoginPage, HomePage etc.) extend this and complete the missing parts.
 *
 * Inheritance: all page classes automatically get click(), type(), getText() etc.
 *              without having to write them again.
 *
 * Encapsulation: helpers are "protected" — only this class and its subclasses can use them.
 *                Tests cannot call click() directly — they must go through the page methods.
 *
 * Polymorphism: isPageLoaded() is abstract — every page must override it with its own check.
 */
public abstract class BasePage implements IPage {

    protected final WebDriver  driver;
    protected final WaitUtils  waitUtils;

    protected BasePage(WebDriver driver) {
        this.driver    = driver;
        this.waitUtils = new WaitUtils(driver);
        // PageFactory wires up all @FindBy annotated fields in the subclass automatically
        PageFactory.initElements(driver, this);
    }

    // ── Protected helpers — available to all page subclasses ─────────────────

    /**
     * Waits for the element to be clickable, then clicks it.
     */
    protected void click(WebElement element) {
        waitUtils.waitForClickable(element).click();
    }

    /**
     * Waits for the element to be visible, clears any existing text, then types.
     */
    protected void type(WebElement element, String text) {
        waitUtils.waitForVisible(element);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Waits for the element to be visible, then returns its text (trimmed).
     */
    protected String getText(WebElement element) {
        waitUtils.waitForVisible(element);
        return element.getText().trim();
    }

    /**
     * Selects an option from a <select> dropdown by its visible text.
     */
    protected void selectByVisibleText(WebElement dropdown, String text) {
        waitUtils.waitForVisible(dropdown);
        new Select(dropdown).selectByVisibleText(text);
    }

    /**
     * Returns the currently selected option text from a <select> dropdown.
     */
    protected String getSelectedOption(WebElement dropdown) {
        waitUtils.waitForVisible(dropdown);
        return new Select(dropdown).getFirstSelectedOption().getText().trim();
    }

    /**
     * Scrolls the page so the element comes into view.
     */
    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // ── IPage contract ────────────────────────────────────────────────────────

    /**
     * Every concrete page MUST override this and define what "loaded" means for it.
     */
    @Override
    public abstract boolean isPageLoaded();

    /**
     * Shared for all pages — just returns the browser title.
     */
    @Override
    public String getPageTitle() {
        return driver.getTitle();
    }
}