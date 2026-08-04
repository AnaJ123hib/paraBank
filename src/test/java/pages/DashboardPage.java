package pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends PageObject {
    @FindBy (css = ".leftmenu") private WebElementFacade leftMenu;

    public boolean isDisplayed() {
        return leftMenu.isVisible();
    }
}
