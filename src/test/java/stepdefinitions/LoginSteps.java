package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigManager;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {
    LoginPage loginPage;
    DashboardPage dashboardPage;
    @Given("the user is on login page")
    public void theUserIsOnLoginPage() {
        loginPage.openApplication();
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        loginPage.loginAsAdmin();
    }

    @Then("the account overview page should be displayed")
    public void theAccountOverviewPageShouldBeDisplayed() {
        assertThat(dashboardPage.isDisplayed()).isTrue();
    }

    @When("the user attempts to log in without entering a password")
    public void theUserLogsInWithoutEnteringAPassword() {
        loginPage.login(ConfigManager.getUsername(), "");
    }

    @When("the user attempts to log in without entering a username")
    public void theUserLogsInWithoutEnteringAUsername() {
        loginPage.login("", ConfigManager.getPassword());
    }

    @When("the user attempts to log in without username and password")
    public void theUserLogsInWithoutUsernameAndPassword() {
        loginPage.login("", "");
    }

    @Then("the user should see the message {string}")
    public void theUserShouldSeeTheMessage(String errorMessage) {
        assertThat(loginPage.getErrorMessage()).isEqualTo(errorMessage);
    }
}
