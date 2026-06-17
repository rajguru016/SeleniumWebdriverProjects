package com.framework.tests.smoke;

import com.framework.base.BaseTest;
import com.framework.pages.CheckboxPage;
import com.framework.pages.DropdownPage;
import com.framework.pages.HomePage;
import com.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Smoke tests for the home page.
 * These are fast sanity checks. They run in every CI pipeline to confirm the site is up.
 * All tagged with group "smoke" so they are picked up by testng-smoke.xml.
 */
public class HomePageSmokeTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "Home page should load and have a non-empty title")
    public void homePageLoads() {
        HomePage page = new HomePage(getDriver());
        Assert.assertTrue(page.isPageLoaded(),
            "Expected to be on the home page. URL was: " + getDriver().getCurrentUrl());
        Assert.assertFalse(page.getPageTitle().isEmpty(),
            "Page title should not be empty");
    }

    @Test(groups = {"smoke"}, description = "Home page heading should say Available Examples")
    public void homePageHeadingIsCorrect() {
        HomePage page  = new HomePage(getDriver());
        String heading = page.getHeadingText();
        Assert.assertTrue(heading.toLowerCase().contains("welcome to the-internet"),
            "Heading should contain 'Available Examples'. Actual: " + heading);
    }

    @Test(groups = {"smoke"}, description = "Clicking Form Authentication should open Login page")
    public void canNavigateToLogin() {
        LoginPage loginPage = new HomePage(getDriver()).navigateToLogin();
        Assert.assertTrue(loginPage.isPageLoaded(),
            "Expected Login page after clicking link. URL: " + getDriver().getCurrentUrl());
    }

    @Test(groups = {"smoke"}, description = "Clicking Checkboxes should open Checkboxes page")
    public void canNavigateToCheckboxes() {
        CheckboxPage page = new HomePage(getDriver()).navigateToCheckboxes();
        Assert.assertTrue(page.isPageLoaded(),
            "Expected Checkboxes page. URL: " + getDriver().getCurrentUrl());
    }

    @Test(groups = {"smoke"}, description = "Clicking Dropdown should open Dropdown page")
    public void canNavigateToDropdown() {
        DropdownPage page = new HomePage(getDriver()).navigateToDropdown();
        Assert.assertTrue(page.isPageLoaded(),
            "Expected Dropdown page. URL: " + getDriver().getCurrentUrl());
    }
}