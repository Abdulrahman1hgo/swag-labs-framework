package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {
    private By header = By.cssSelector("[data-test='complete-header']");
    private By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public String getHeader() {
        return text(header);
    }

    public ProductsPage backHome() {
        click(backHomeButton);
        return new ProductsPage(driver);
    }
}