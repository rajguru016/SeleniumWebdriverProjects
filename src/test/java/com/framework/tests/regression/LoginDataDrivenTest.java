package com.framework.tests.regression;

import com.framework.base.BaseTest;
import com.framework.config.ConfigReader;
import com.framework.models.LoginData;
import com.framework.pages.LoginPage;
import com.framework.pages.SecureAreaPage;
import com.framework.utils.CSVDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * What it does: Runs the login test with multiple sets of data. 
 * Demonstrates two DataProvider approaches — one reads data from Java code, 
 * the other reads from the CSV file. Both use the same test logic.
 * 
 * 
 * Data-driven login tests.
 *
 * DataProvider 1 (loginDataFromObjects): data is written directly in Java using the Builder pattern.
 * DataProvider 2 (loginDataFromCSV): data is read from login_data.csv.
 *
 * Both DataProviders feed the SAME private runLoginAssertion() method.
 * This is the DRY principle — Do Not Repeat Yourself.
 * The assertion logic is written once and reused by both providers.
 */
public class LoginDataDrivenTest extends BaseTest {

    // ── DataProvider 1: data written as Java objects ──────────────────────────

    @DataProvider(name = "loginDataFromObjects")
    public Object[][] loginDataFromObjects() {
        return new Object[][] {
            { new LoginData.Builder()
                .username("tomsmith").password("SuperSecretPassword!")
                .expectedSuccess(true).testDescription("Valid credentials").build() },

            { new LoginData.Builder()
                .username("tomsmith").password("WrongPassword!")
                .expectedSuccess(false).testDescription("Wrong password").build() },

            { new LoginData.Builder()
                .username("invaliduser").password("SuperSecretPassword!")
                .expectedSuccess(false).testDescription("Invalid username").build() },

            { new LoginData.Builder()
                .username("").password("SuperSecretPassword!")
                .expectedSuccess(false).testDescription("Empty username").build() },

            { new LoginData.Builder()
                .username("tomsmith").password("")
                .expectedSuccess(false).testDescription("Empty password").build() },
        };
    }

    // ── DataProvider 2: data read from CSV file ───────────────────────────────

    @DataProvider(name = "loginDataFromCSV")
    public Object[][] loginDataFromCSV() {
        // CSV columns: username, password, expectedSuccess, testDescription
        Object[][] rawRows = CSVDataReader.readAll("testdata/login_data.csv");
        Object[][] result  = new Object[rawRows.length][1];

        for (int i = 0; i < rawRows.length; i++) {
            String[] row = (String[]) rawRows[i];
            result[i][0] = new LoginData.Builder()
                .username(row[0].trim())
                .password(row[1].trim())
                .expectedSuccess(Boolean.parseBoolean(row[2].trim()))
                .testDescription(row[3].trim())
                .build();
        }
        return result;
    }

    // ── Tests ─────────────────────────────────────────────────────────────────

    @Test(
        groups       = {"regression"},
        dataProvider = "loginDataFromObjects",
        description  = "Login test using data written as Java objects"
    )
    public void loginTest_fromObjects(LoginData data) {
        System.out.println("[Objects] Running: " + data);
        runLoginAssertion(data);
    }

    @Test(
        groups       = {"regression"},
        dataProvider = "loginDataFromCSV",
        description  = "Login test using data read from CSV file"
    )
    public void loginTest_fromCSV(LoginData data) {
        System.out.println("[CSV] Running: " + data);
        runLoginAssertion(data);
    }

    // ── Shared assertion logic (used by BOTH tests above) ────────────────────

    private void runLoginAssertion(LoginData data) {
        getDriver().get(ConfigReader.getInstance().getLoginUrl());
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(data.getUsername(), data.getPassword());

        if (data.isExpectedSuccess()) {
            // Should land on the Secure Area
            SecureAreaPage securePage = new SecureAreaPage(getDriver());
            Assert.assertTrue(securePage.isPageLoaded(),
                data + " — expected Secure Area. URL: " + getDriver().getCurrentUrl());
            Assert.assertTrue(
                securePage.getSuccessBannerText().contains("You logged into a secure area"),
                data + " — success banner text mismatch");
        } else {
            // Should stay on Login with an error message
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                data + " — expected an error message but none appeared");
        }
    }
}