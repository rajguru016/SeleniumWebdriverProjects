package com.framework.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * What it does: Creates the browser (WebDriver). Tests never create a browser directly. They ask the factory and the factory decides how to set it up.
 * 
 * Java principle: Factory Pattern
 * 
 * Factory class that creates WebDriver instances.
 *
 * Factory Pattern means: instead of tests calling "new ChromeDriver()" directly,
 * they call DriverFactory.createDriver("chrome", false).
 * This way, all browser setup is in one place. Adding Firefox took one method here —
 * no test files needed to change.
 */
public final class DriverFactory {

    // Lock for thread-safe WebDriverManager setup
    private static final Object WDM_LOCK = new Object();

    // Private constructor — this class should never be instantiated
    private DriverFactory() {}

    /**
     * Creates and returns a WebDriver for the given browser.
     *
     * @param browser  "chrome" or "firefox"
     * @param headless true = no visible browser window, false = browser opens visibly
     */
    public static WebDriver createDriver(String browser, boolean headless) {
        switch (browser.toLowerCase().trim()) {
            case "firefox":
                return createFirefoxDriver(headless);
            case "chrome":
            default:
                return createChromeDriver(headless);
        }
    }

    // ── Private methods — one per browser ────────────────────────────────────

    private static WebDriver createChromeDriver(boolean headless) {
        // Synchronize WebDriverManager setup to prevent race conditions in parallel tests
        synchronized (WDM_LOCK) {
            WebDriverManager.chromedriver().setup(); // auto-downloads the right ChromeDriver
        }
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new"); // modern headless mode
        }
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");
        // Add stability options for parallel execution
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        // Synchronize WebDriverManager setup to prevent race conditions in parallel tests
        synchronized (WDM_LOCK) {
            WebDriverManager.firefoxdriver().setup();
        }
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("--headless");
        }
        options.addArguments("--width=1920");
        options.addArguments("--height=1080");
        return new FirefoxDriver(options);
    }
}