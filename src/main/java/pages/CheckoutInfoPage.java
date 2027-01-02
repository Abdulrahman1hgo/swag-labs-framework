package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInfoPage extends BasePage {
    private By firstNameBox = By.id("first-name");
    private By lastNameBox = By.id("last-name");
    private By zipBox = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutInfoPage fill(String first, String last, String zip) {
        type(firstNameBox, first);
        type(lastNameBox, last);
        type(zipBox, zip);
        return this;
    }

    public String continueExpectingError() {
        click(continueButton);
        return text(errorMessage);
    }

    public CheckoutOverviewPage continueToOverview() {
        click(continueButton);
        return new CheckoutOverviewPage(driver);
    }
}
