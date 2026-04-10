package com.automation.bdd.steps;

import com.automation.bdd.context.UiScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for the Login feature.
 *
 * <p>Uses {@link UiScenarioContext} injected by PicoContainer to access page objects.
 * Page objects are fetched lazily from the context, ensuring the browser is already
 * initialised by the time they are constructed.</p>
 */
public class LoginSteps {

    private final UiScenarioContext ctx;

    /**
     * Constructor-injected by PicoContainer.
     *
     * @param ctx the scenario-scoped UI context
     */
    public LoginSteps(UiScenarioContext ctx) {
        this.ctx = ctx;
    }

    /**
     * Navigates to the login page.
     */
    @Given("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        ctx.getLoginPage().open();
    }

    /**
     * Performs login with the provided credentials.
     *
     * @param username the username string from the Gherkin step
     * @param password the password string from the Gherkin step
     */
    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsIn(String username, String password) {
        ctx.getLoginPage().login(username, password);
    }

    /**
     * Asserts the secure area heading contains the expected text.
     *
     * @param expectedText the expected partial heading text
     */
    @Then("the secure area heading contains {string}")
    public void theSecureAreaHeadingContains(String expectedText) {
        String heading = ctx.getSecureAreaPage().getHeading();
        Assert.assertTrue(heading.contains(expectedText),
                "Secure area heading should contain: \"" + expectedText + "\" but was: \"" + heading + "\"");
    }

    /**
     * Asserts the flash message on the current page contains the expected text.
     *
     * <p>Routes to {@link com.automation.ui.pages.SecureAreaPage} when the user is
     * logged in, otherwise to {@link com.automation.ui.pages.LoginPage}.</p>
     *
     * @param expectedText the expected partial flash message text
     */
    @Then("the flash message contains {string}")
    public void theFlashMessageContains(String expectedText) {
        String flash = ctx.getSecureAreaPage().isLoggedIn()
                ? ctx.getSecureAreaPage().getFlashMessage()
                : ctx.getLoginPage().getFlashMessage();
        Assert.assertTrue(flash.contains(expectedText),
                "Flash message should contain: \"" + expectedText + "\" but was: \"" + flash + "\"");
    }

    /**
     * Clicks the logout button on the secure area page.
     */
    @And("the user clicks logout")
    public void theUserClicksLogout() {
        ctx.getSecureAreaPage().logout();
    }
}
