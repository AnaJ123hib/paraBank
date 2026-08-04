package pages;

import org.openqa.selenium.By;
import utils.ConfigManager;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {
    @FindBy(name = "username") private WebElementFacade usernameInput;
    @FindBy(name = "password") private WebElementFacade passwordInput;
    @FindBy (css = "input[value='Log In']")
    private WebElementFacade loginButton;
    @FindBy (css = ".error") private WebElementFacade errorMessage;

    public void openApplication() {
        open();
        waitFor(usernameInput);
    }

    public void loginAsAdmin() {
        usernameInput.type(ConfigManager.getUsername());
        passwordInput.type(ConfigManager.getPassword());
        loginButton.click();
    }

    public void login(String username, String password) {
        usernameInput.type(username);
        passwordInput.type(password);
        loginButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText()
                .replaceAll("\\s+", " ")
                .trim();
    }
}
