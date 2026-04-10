package com.automation.ui.tests;

import com.automation.ui.pages.DropdownPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * UI tests for the Dropdown page on the-internet.herokuapp.com.
 */
public class DropdownTest extends BaseUITest {

    @Test(groups = "ui", description = "Default selected option should be the placeholder text")
    public void testDefaultSelection() {
        DropdownPage dropdownPage = new DropdownPage();
        dropdownPage.open();
        String label = dropdownPage.getSelectedLabel();
        Assert.assertTrue(label.contains("Please select an option"),
                "Default selection should be the placeholder option");
    }

    @Test(groups = "ui", description = "Selecting Option 1 by label should update the dropdown value")
    public void testSelectOptionOneByLabel() {
        DropdownPage dropdownPage = new DropdownPage();
        dropdownPage.open();
        dropdownPage.selectByLabel("Option 1");
        Assert.assertEquals(dropdownPage.getSelectedLabel(), "Option 1",
                "Selected label should be 'Option 1'");
    }

    @Test(groups = "ui", description = "Selecting Option 2 by label should update the dropdown value")
    public void testSelectOptionTwoByLabel() {
        DropdownPage dropdownPage = new DropdownPage();
        dropdownPage.open();
        dropdownPage.selectByLabel("Option 2");
        Assert.assertEquals(dropdownPage.getSelectedLabel(), "Option 2",
                "Selected label should be 'Option 2'");
    }

    @Test(groups = "ui", description = "Selecting by value '1' should show Option 1 as selected")
    public void testSelectByValue() {
        DropdownPage dropdownPage = new DropdownPage();
        dropdownPage.open();
        dropdownPage.selectByValue("1");
        Assert.assertEquals(dropdownPage.getSelectedValue(), "1",
                "Selected value should be '1'");
    }
}
