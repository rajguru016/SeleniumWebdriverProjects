package com.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * What it does: Provides explicit wait methods so tests wait for elements to be ready before interacting with them. Has multiple versions of the same method name to handle different situations.
 * 
 * Java principle: Polymorphism via Method Overloading
 * 
 * Helper class for explicit waits.
 *
 * Method Overloading (Polymorphism): the same method name waitForVisible()
 * exists in 3 different versions:
 *   - waitForVisible(By locator)                  → use when you have a locator
 *   - waitForVisible(WebElement element)          → use when you already have the element
 *   - waitForVisible(By locator, int seconds)     → use when you want a custom timeout
 *
 * Java picks the right version based on what you pass in.
 */
public class WaitUtils {

    private final WebDriver driver;
    private final WebDriverWait defaultWait; // 15-second default timeout

    public WaitUtils(WebDriver driver) {
        this.driver      = driver;
        this.defaultWait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ── waitForVisible — 3 overloads ─────────────────────────────────────────

    /** Wait for element found by locator to become visible (default 15s timeout) */
    public WebElement waitForVisible(By locator) {
        return defaultWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Wait for an already-found WebElement to become visible (default 15s timeout) */
    public WebElement waitForVisible(WebElement element) {
        return defaultWait.until(ExpectedConditions.visibilityOf(element));
    }

    /** Wait for element found by locator, with a custom timeout in seconds */
    public WebElement waitForVisible(By locator, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ── waitForClickable — 2 overloads ───────────────────────────────────────

    /** Wait until the element found by locator is clickable */
    public WebElement waitForClickable(By locator) {
        return defaultWait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Wait until the given WebElement is clickable */
    public WebElement waitForClickable(WebElement element) {
        return defaultWait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // ── Other wait helpers ────────────────────────────────────────────────────

    /** Wait until the element exists in the DOM (may not be visible yet) */
    public WebElement waitForPresence(By locator) {
        return defaultWait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /** Wait until the current URL contains the given text */
    public boolean waitForUrlToContain(String urlFragment) {
        return defaultWait.until(ExpectedConditions.urlContains(urlFragment));
    }

    /** Wait until the element disappears */
    public boolean waitForInvisibility(By locator) {
        return defaultWait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}