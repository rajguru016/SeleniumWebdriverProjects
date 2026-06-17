package com.framework.tests.smoke;

import com.framework.base.BaseTest;
import com.framework.config.ConfigReader;
import com.framework.pages.LoginPage;
import com.framework.pages.SecureAreaPage;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * What it does: Verifies the login happy path — valid credentials log you in, 
 * logout returns to login page
 */
@Epic("Authentication")          // top-level grouping in report
@Feature("Login Flow")           // second-level grouping
public class LoginSmokeTest extends BaseTest {

    private static final String VALID_USER = "tomsmith";
    private static final String VALID_PASS = "SuperSecretPassword!";

    //Login page should load correctly
    @Test(groups = {"smoke"}, description = "Login page should load correctly")
    public void loginPageLoads() {
        getDriver().get(ConfigReader.getInstance().getLoginUrl());
        LoginPage loginPage = new LoginPage(getDriver());
        Assert.assertTrue(loginPage.isPageLoaded(),
            "Expected Login page. URL: " + getDriver().getCurrentUrl());
        Assert.assertTrue(loginPage.getPageTitle().toLowerCase().contains("the internet"),
            "Title should contain 'The Internet'");
    }

    @Test(groups = {"smoke"}, description = "Valid credentials should land on Secure Area page")
    @Story("Valid credentials log in successfully")   // third-level grouping
    @Severity(SeverityLevel.CRITICAL)
    @Description("Submits valid username/password and asserts Secure Area loads")
    public void validLoginSucceeds() {
        getDriver().get(ConfigReader.getInstance().getLoginUrl());
        new LoginPage(getDriver()).login(VALID_USER, VALID_PASS);

        SecureAreaPage securePage = new SecureAreaPage(getDriver());
        Assert.assertTrue(
            securePage.getSuccessBannerText().contains("You logged into a secure area"),
            "Success banner text mismatch. Actual: " + securePage.getSuccessBannerText());
    }

    @Test(groups = {"smoke"}, description = "Logout should return to the Login page")
    public void logoutReturnsToLogin() {
        getDriver().get(ConfigReader.getInstance().getLoginUrl());
        new LoginPage(getDriver()).login(VALID_USER, VALID_PASS);

        LoginPage afterLogout = new SecureAreaPage(getDriver()).clickLogout();
        Assert.assertTrue(afterLogout.isPageLoaded(),
            "Expected Login page after logout. URL: " + getDriver().getCurrentUrl());
    }
}