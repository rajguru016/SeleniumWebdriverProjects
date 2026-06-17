package com.framework.driver;

import com.framework.config.ConfigReader;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/**
 * What it does: Keeps a separate browser instance for each test thread. This makes the framework safe for parallel test runs — two tests running at the same time each get their own browser and never interfere with each other.
 * 
 * Java principle: ThreadLocal pattern
 * 
 * Manages the WebDriver lifecycle using ThreadLocal.
 *
 * ThreadLocal means: each thread (each running test) gets its OWN copy of the WebDriver.
 * Thread 1 gets Browser A. Thread 2 gets Browser B. They never share or conflict.
 * This is essential for running tests in parallel.
 */
public final class DriverManager {

    // Each thread gets its own WebDriver stored here
    private static final ThreadLocal<WebDriver> DRIVER_THREAD = new ThreadLocal<>();

    private DriverManager() {}

    /**
     * Creates a new browser for the current thread.
     * Call this at the start of each test (in @BeforeMethod).
     */
    public static void initDriver() {
        ConfigReader config = ConfigReader.getInstance();
        WebDriver driver = DriverFactory.createDriver(
            config.getBrowser(),
            config.isHeadless()
        );
        // Set how long to wait for elements and pages to load
        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
        driver.manage().timeouts()
              .pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
        driver.manage().window().maximize();
        DRIVER_THREAD.set(driver); // store in this thread's slot
    }

    /**
     * Returns the browser belonging to the current thread.
     */
    public static WebDriver getDriver() {
        WebDriver driver = DRIVER_THREAD.get();
        if (driver == null) {
            throw new IllegalStateException(
                "WebDriver not initialised. Make sure initDriver() is called in @BeforeMethod.");
        }
        return driver;
    }

    /**
     * Closes the browser and cleans up.
     * Call this at the end of each test (in @AfterMethod).
     */
    public static void quitDriver() {
        WebDriver driver = DRIVER_THREAD.get();
        if (driver != null) {
            driver.quit();
            DRIVER_THREAD.remove(); // remove from ThreadLocal to prevent memory leaks
        }
    }
}