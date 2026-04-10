package com.automation.bdd.steps;

import com.automation.bdd.context.UiScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for the Dropdown feature.
 */
public class DropdownSteps {

    private final UiScenarioContext ctx;

    /**
     * Constructor-injected by PicoContainer.
     *
     * @param ctx the scenario-scoped UI context
     */
    public DropdownSteps(UiScenarioContext ctx) {
        this.ctx = ctx;
    }

    /**
     * Navigates to the dropdown page.
     */
    @Given("the user navigates to the dropdown page")
    public void theUserNavigatesToTheDropdownPage() {
        ctx.getDropdownPage().open();
    }

    /**
     * Asserts the currently selected option label contains the expected text.
     *
     * @param expectedText the expected partial label text
     */
    @Then("the selected label contains {string}")
    public void theSelectedLabelContains(String expectedText) {
        String label = ctx.getDropdownPage().getSelectedLabel();
        Assert.assertTrue(label.contains(expectedText),
                "Selected label should contain: \"" + expectedText + "\" but was: \"" + label + "\"");
    }

    /**
     * Asserts the currently selected option label equals the expected text exactly.
     *
     * @param expectedLabel the expected exact label string
     */
    @Then("the selected label is {string}")
    public void theSelectedLabelIs(String expectedLabel) {
        Assert.assertEquals(ctx.getDropdownPage().getSelectedLabel(), expectedLabel,
                "Selected label mismatch");
    }

    /**
     * Asserts the currently selected option value equals the expected value.
     *
     * @param expectedValue the expected value attribute string
     */
    @Then("the selected value is {string}")
    public void theSelectedValueIs(String expectedValue) {
        Assert.assertEquals(ctx.getDropdownPage().getSelectedValue(), expectedValue,
                "Selected value mismatch");
    }

    /**
     * Selects a dropdown option by its visible label text.
     *
     * @param label the visible option text
     */
    @When("the user selects the option with label {string}")
    public void theUserSelectsTheOptionWithLabel(String label) {
        ctx.getDropdownPage().selectByLabel(label);
    }

    /**
     * Selects a dropdown option by its value attribute.
     *
     * @param value the option value attribute string
     */
    @When("the user selects the option with value {string}")
    public void theUserSelectsTheOptionWithValue(String value) {
        ctx.getDropdownPage().selectByValue(value);
    }
}
