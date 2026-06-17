package com.framework.tests.regression;

import com.framework.base.BaseTest;
import com.framework.config.ConfigReader;
import com.framework.models.DropdownData;
import com.framework.pages.DropdownPage;
import com.framework.utils.CSVDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * What it does: Tests dropdown selection using both Java object data and CSV 
 * data. Same two-DataProvider approach as the login test.
 */
public class DropdownDataDrivenTest extends BaseTest {

    // ── DataProvider 1: Java objects ─────────────────────────────────────────

    @DataProvider(name = "dropdownDataFromObjects")
    public Object[][] dropdownDataFromObjects() {
        return new Object[][] {
            { new DropdownData("Option 1", "1") },
            { new DropdownData("Option 2", "2") },
        };
    }

    // ── DataProvider 2: CSV file ──────────────────────────────────────────────

    @DataProvider(name = "dropdownDataFromCSV")
    public Object[][] dropdownDataFromCSV() {
        // CSV columns: optionText, expectedValue
        Object[][] rawRows = CSVDataReader.readAll("testdata/dropdown_data.csv");
        Object[][] result  = new Object[rawRows.length][1];
        for (int i = 0; i < rawRows.length; i++) {
            String[] row = (String[]) rawRows[i];
            result[i][0] = new DropdownData(row[0].trim(), row[1].trim());
        }
        return result;
    }

    // ── Tests ─────────────────────────────────────────────────────────────────

    @Test(
        groups       = {"regression"},
        dataProvider = "dropdownDataFromObjects",
        description  = "Dropdown selection test using Java object data"
    )
    public void dropdownTest_fromObjects(DropdownData data) {
        System.out.println("[Objects] Running: " + data);
        runDropdownAssertion(data);
    }

    @Test(
        groups       = {"regression"},
        dataProvider = "dropdownDataFromCSV",
        description  = "Dropdown selection test using CSV data"
    )
    public void dropdownTest_fromCSV(DropdownData data) {
        System.out.println("[CSV] Running: " + data);
        runDropdownAssertion(data);
    }

    @Test(groups = {"regression"}, description = "Default dropdown state should show the placeholder")
    public void dropdownDefaultIsPlaceholder() {
        getDriver().get(ConfigReader.getInstance().getDropdownUrl());
        DropdownPage page = new DropdownPage(getDriver());
        Assert.assertTrue(page.isPageLoaded(),
            "Expected Dropdown page. URL: " + getDriver().getCurrentUrl());
        String selected = page.getSelectedOptionText();
        Assert.assertTrue(selected.toLowerCase().contains("please select"),
            "Default option should be the placeholder. Actual: " + selected);
    }

    // ── Shared assertion ──────────────────────────────────────────────────────

    private void runDropdownAssertion(DropdownData data) {
        getDriver().get(ConfigReader.getInstance().getDropdownUrl());
        DropdownPage page = new DropdownPage(getDriver());
        Assert.assertTrue(page.isPageLoaded(),
            "Expected Dropdown page. URL: " + getDriver().getCurrentUrl());

        page.selectByVisibleText(data.getOptionText());

        String selected = page.getSelectedOptionText();
        Assert.assertEquals(selected, data.getOptionText(),
            "Selected text mismatch. Expected: '" + data.getOptionText()
            + "', Actual: '" + selected + "'");
    }
}