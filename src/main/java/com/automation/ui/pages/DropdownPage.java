package com.automation.ui.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.SelectOption;

/**
 * Page object for the Dropdown page at {@code /dropdown} on the-internet.herokuapp.com.
 */
public class DropdownPage extends BasePage {

    private final Locator dropdown;

    /**
     * Constructs the {@code DropdownPage} and initialises all locators.
     */
    public DropdownPage() {
        super();
        this.dropdown = page.locator("#dropdown");
    }

    /**
     * Navigates to the dropdown page.
     */
    public void open() {
        navigateTo("/dropdown");
    }

    /**
     * Selects an option by its visible text label.
     *
     * @param label the visible text of the option to select
     */
    public void selectByLabel(String label) {
        log.debug("Selecting dropdown option by label: {}", label);
        dropdown.selectOption(new SelectOption().setLabel(label));
    }

    /**
     * Selects an option by its {@code value} attribute.
     *
     * @param value the value attribute of the option to select
     */
    public void selectByValue(String value) {
        log.debug("Selecting dropdown option by value: {}", value);
        dropdown.selectOption(value);
    }

    /**
     * Returns the {@code value} attribute of the currently selected option.
     *
     * @return the selected option's value string
     */
    public String getSelectedValue() {
        return dropdown.inputValue();
    }

    /**
     * Returns the visible text of the currently selected option.
     *
     * @return the selected option label
     */
    public String getSelectedLabel() {
        return (String) dropdown.evaluate(
                "el => el.options[el.selectedIndex] ? el.options[el.selectedIndex].text : ''");
    }
}
