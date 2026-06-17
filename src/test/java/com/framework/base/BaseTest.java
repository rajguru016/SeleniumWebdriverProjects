package com.framework.base;

import com.framework.config.ConfigReader;
import com.framework.driver.DriverManager;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * What it does: The parent class for all test classes. It handles starting 
 * and stopping the browser before and after every test automatically, 
 * using TestNG annotations.
 * 
 * Java principles: Inheritance, Template Method Pattern
 * 
 * Abstract base for all test classes.
 *
 * Inheritance: every test class extends BaseTest and automatically gets
 *              setUp() and tearDown() — no need to write them in each test.
 *
 * Template Method Pattern: setUp and tearDown are the fixed steps.
 *                          The actual @Test methods are the variable part that each class fills in.
 *
 * How to use:
 *   public class MyTest extends BaseTest {
 *       @Test
 *       public void myTest() {
 *           // driver is already ready to use — BaseTest set it up
 *           driver.get("https://...");
 *       }
 *   }
 */
public abstract class BaseTest {

    /**
     * Returns the WebDriver for the current thread.
     * Safe for parallel="methods" because DriverManager uses ThreadLocal internally —
     * each thread always gets back its own browser session.
     */
    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    /**
     * Runs BEFORE every @Test method.
     * Creates a fresh browser and navigates to the base URL.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        getDriver().get(ConfigReader.getInstance().getBaseUrl());
    }

    /**
     * Runs AFTER every @Test method — even if the test failed.
     * Closes the browser and cleans up resources.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) { // TestNG passes ITestResult if you declare it
        //attach screenshots on failure. 
        // The natural place for that in this framework is BaseTest.tearDown(), 
        // since it already runs alwaysRun = true:
        if (result.getStatus() == ITestResult.FAILURE) {
            Allure.addAttachment("Screenshot",
            new ByteArrayInputStream(
                ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES)));
        }
        DriverManager.quitDriver();
    }
}
