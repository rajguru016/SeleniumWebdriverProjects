package com.framework;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HelloWorldTest {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        // Auto-download and configure ChromeDriver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Remove the next line if you want to see the browser window
        //options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        System.out.println("✅ Browser launched successfully");
    }

    @Test
    public void helloWorldTest() {
        // Navigate to Google
        driver.get("https://www.google.com");

        // Get the page title
        String title = driver.getTitle();
        System.out.println("Page title: " + title);

        // Hello World assertion
        System.out.println("Hello, World! Selenium + TestNG is working!");
        Assert.assertTrue(title.contains("Google"), "Title should contain 'Google'");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed successfully");
        }
    }
}