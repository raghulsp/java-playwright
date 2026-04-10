package com.automation.ui.tests;

import com.automation.ui.pages.CheckboxesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * UI tests for the Checkboxes page on the-internet.herokuapp.com.
 */
public class CheckboxesTest extends BaseUITest {

    @Test(groups = "ui", description = "Checkboxes page should display exactly two checkboxes")
    public void testCheckboxCount() {
        CheckboxesPage checkboxesPage = new CheckboxesPage();
        checkboxesPage.open();
        Assert.assertEquals(checkboxesPage.getCheckboxCount(), 2,
                "There should be exactly 2 checkboxes on the page");
    }

    @Test(groups = "ui", description = "First checkbox should be unchecked by default")
    public void testFirstCheckboxUncheckedByDefault() {
        CheckboxesPage checkboxesPage = new CheckboxesPage();
        checkboxesPage.open();
        Assert.assertFalse(checkboxesPage.isChecked(0),
                "First checkbox should be unchecked on page load");
    }

    @Test(groups = "ui", description = "Second checkbox should be checked by default")
    public void testSecondCheckboxCheckedByDefault() {
        CheckboxesPage checkboxesPage = new CheckboxesPage();
        checkboxesPage.open();
        Assert.assertTrue(checkboxesPage.isChecked(1),
                "Second checkbox should be checked on page load");
    }

    @Test(groups = "ui", description = "Checking the first checkbox should make it checked")
    public void testCheckFirstCheckbox() {
        CheckboxesPage checkboxesPage = new CheckboxesPage();
        checkboxesPage.open();
        checkboxesPage.check(0);
        Assert.assertTrue(checkboxesPage.isChecked(0),
                "First checkbox should be checked after check()");
    }

    @Test(groups = "ui", description = "Unchecking the second checkbox should make it unchecked")
    public void testUncheckSecondCheckbox() {
        CheckboxesPage checkboxesPage = new CheckboxesPage();
        checkboxesPage.open();
        checkboxesPage.uncheck(1);
        Assert.assertFalse(checkboxesPage.isChecked(1),
                "Second checkbox should be unchecked after uncheck()");
    }
}
