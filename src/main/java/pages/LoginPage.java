package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By usernameBox = By.id("user-name");
    private By passwordBox = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(Config.BASE_URL);
    }

    public String loginExpectingError(String user, String password) {
        type(usernameBox, user);
        type(passwordBox, password);
        click(loginButton);
        return text(errorMessage);
    }

    public ProductsPage loginAs(String user) {
        type(usernameBox, user);
        type(passwordBox, Config.PASSWORD);
        click(loginButton);
        return new ProductsPage(driver);
    }
}
