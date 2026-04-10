package com.automation.bdd.steps;

import com.automation.bdd.context.UiScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for the Checkboxes feature.
 *
 * <p>Gherkin uses 1-based checkbox numbers ("checkbox 1", "checkbox 2") while
 * the underlying {@link com.automation.ui.pages.CheckboxesPage} uses 0-based indexes.
 * All step methods perform the {@code humanIndex - 1} conversion internally.</p>
 */
public class CheckboxesSteps {

    private final UiScenarioContext ctx;

    /**
     * Constructor-injected by PicoContainer.
     *
     * @param ctx the scenario-scoped UI context
     */
    public CheckboxesSteps(UiScenarioContext ctx) {
        this.ctx = ctx;
    }

    /**
     * Navigates to the checkboxes page.
     */
    @Given("the user navigates to the checkboxes page")
    public void theUserNavigatesToTheCheckboxesPage() {
        ctx.getCheckboxesPage().open();
    }

    /**
     * Asserts the total number of checkboxes on the page.
     *
     * @param expectedCount expected number of checkboxes
     */
    @Then("the page contains {int} checkboxes")
    public void thePageContainsCheckboxes(int expectedCount) {
        Assert.assertEquals(ctx.getCheckboxesPage().getCheckboxCount(), expectedCount,
                "Checkbox count mismatch");
    }

    /**
     * Asserts that the given 1-based checkbox is checked.
     *
     * @param humanIndex 1-based checkbox number from Gherkin
     */
    @Then("checkbox {int} is checked")
    public void checkboxIsChecked(int humanIndex) {
        Assert.assertTrue(ctx.getCheckboxesPage().isChecked(humanIndex - 1),
                "Checkbox " + humanIndex + " should be checked");
    }

    /**
     * Asserts that the given 1-based checkbox is unchecked.
     *
     * @param humanIndex 1-based checkbox number from Gherkin
     */
    @Then("checkbox {int} is unchecked")
    public void checkboxIsUnchecked(int humanIndex) {
        Assert.assertFalse(ctx.getCheckboxesPage().isChecked(humanIndex - 1),
                "Checkbox " + humanIndex + " should be unchecked");
    }

    /**
     * Checks the given 1-based checkbox.
     *
     * @param humanIndex 1-based checkbox number from Gherkin
     */
    @When("the user checks checkbox {int}")
    public void theUserChecksCheckbox(int humanIndex) {
        ctx.getCheckboxesPage().check(humanIndex - 1);
    }

    /**
     * Unchecks the given 1-based checkbox.
     *
     * @param humanIndex 1-based checkbox number from Gherkin
     */
    @When("the user unchecks checkbox {int}")
    public void theUserUnchecksCheckbox(int humanIndex) {
        ctx.getCheckboxesPage().uncheck(humanIndex - 1);
    }
}
