package com.framework.tests.regression;

import com.framework.base.BaseTest;
import com.framework.config.ConfigReader;
import com.framework.pages.CheckboxPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * What it does: Tests checking, unchecking, and toggling checkboxes. 
 * Uses a DataProvider to run the toggle test on both checkboxes.
 */
public class CheckboxRegressionTest extends BaseTest {

    @DataProvider(name = "checkboxIndices")
    public Object[][] checkboxIndices() {
        // This runs the toggle test twice — once for index 0, once for index 1
        return new Object[][] { {0}, {1} };
    }

    @Test(groups = {"regression"}, description = "Page should have exactly 2 checkboxes")
    public void pageHasTwoCheckboxes() {
        getDriver().get(ConfigReader.getInstance().getCheckboxesUrl());
        CheckboxPage page = new CheckboxPage(getDriver());
        Assert.assertTrue(page.isPageLoaded(),
            "Expected Checkboxes page. URL: " + getDriver().getCurrentUrl());
        Assert.assertEquals(page.getCheckboxCount(), 2, "Should have exactly 2 checkboxes");
    }

    @Test(
        groups       = {"regression"},
        dataProvider = "checkboxIndices",
        description  = "Toggling a checkbox should flip its state"
    )
    public void toggleFlipsCheckboxState(int index) {
        getDriver().get(ConfigReader.getInstance().getCheckboxesUrl());
        CheckboxPage page = new CheckboxPage(getDriver());

        boolean stateBefore = page.isCheckboxChecked(index);
        page.toggleCheckbox(index);
        boolean stateAfter  = page.isCheckboxChecked(index);

        Assert.assertNotEquals(stateAfter, stateBefore,
            "Checkbox[" + index + "] state should have changed after toggle. Was: " + stateBefore);
    }

    @Test(groups = {"regression"}, description = "checkCheckbox() should make an unchecked box checked")
    public void checkingUncheckedBoxMakesItChecked() {
        getDriver().get(ConfigReader.getInstance().getCheckboxesUrl());
        CheckboxPage page = new CheckboxPage(getDriver());
        page.uncheckCheckbox(0); // ensure we start unchecked
        page.checkCheckbox(0);
        Assert.assertTrue(page.isCheckboxChecked(0),
            "Checkbox[0] should be checked after calling checkCheckbox(0)");
    }

    @Test(groups = {"regression"}, description = "uncheckCheckbox() should make a checked box unchecked")
    public void uncheckingCheckedBoxMakesItUnchecked() {
        getDriver().get(ConfigReader.getInstance().getCheckboxesUrl());
        CheckboxPage page = new CheckboxPage(getDriver());
        page.checkCheckbox(1); // ensure we start checked
        page.uncheckCheckbox(1);
        Assert.assertFalse(page.isCheckboxChecked(1),
            "Checkbox[1] should be unchecked after calling uncheckCheckbox(1)");
    }

    @Test(groups = {"regression"}, description = "Calling checkCheckbox twice should still leave it checked")
    public void doubleCheckIsIdempotent() {
        getDriver().get(ConfigReader.getInstance().getCheckboxesUrl());
        CheckboxPage page = new CheckboxPage(getDriver());
        page.checkCheckbox(0);
        page.checkCheckbox(0); // second call should do nothing
        Assert.assertTrue(page.isCheckboxChecked(0),
            "Checkbox[0] should still be checked after calling checkCheckbox twice");
    }
}