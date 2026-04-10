package com.automation.ui.pages;

import com.microsoft.playwright.Locator;

/**
 * Page object for the Checkboxes page at {@code /checkboxes} on the-internet.herokuapp.com.
 */
public class CheckboxesPage extends BasePage {

    private final Locator checkboxes;

    /**
     * Constructs the {@code CheckboxesPage} and initialises all locators.
     */
    public CheckboxesPage() {
        super();
        this.checkboxes = page.locator("#checkboxes input[type='checkbox']");
    }

    /**
     * Navigates to the checkboxes page.
     */
    public void open() {
        navigateTo("/checkboxes");
    }

    /**
     * Returns the total number of checkboxes on the page.
     *
     * @return the checkbox count
     */
    public int getCheckboxCount() {
        return checkboxes.count();
    }

    /**
     * Returns whether the checkbox at the given zero-based index is checked.
     *
     * @param index the zero-based index of the checkbox
     * @return {@code true} if the checkbox is checked
     */
    public boolean isChecked(int index) {
        return checkboxes.nth(index).isChecked();
    }

    /**
     * Checks the checkbox at the given index if it is not already checked.
     *
     * @param index the zero-based index of the checkbox to check
     */
    public void check(int index) {
        Locator box = checkboxes.nth(index);
        if (!box.isChecked()) {
            box.check();
            log.debug("Checked checkbox at index {}", index);
        }
    }

    /**
     * Unchecks the checkbox at the given index if it is currently checked.
     *
     * @param index the zero-based index of the checkbox to uncheck
     */
    public void uncheck(int index) {
        Locator box = checkboxes.nth(index);
        if (box.isChecked()) {
            box.uncheck();
            log.debug("Unchecked checkbox at index {}", index);
        }
    }
}
