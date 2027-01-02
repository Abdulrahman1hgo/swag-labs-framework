package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.PriceReader;

import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPage extends BasePage {
    private By itemTotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private By taxLabel = By.cssSelector("[data-test='tax-label']");
    private By totalLabel = By.cssSelector("[data-test='total-label']");
    private By itemPrice = By.cssSelector("[data-test='inventory-item-price']");
    private By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public double getItemTotal() {
        return PriceReader.read(text(itemTotalLabel));
    }

    public double getTax() {
        return PriceReader.read(text(taxLabel));
    }

    public double getTotal() {
        return PriceReader.read(text(totalLabel));
    }

    public List<Double> getItemPrices() {
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrice));
        List<Double> prices = new ArrayList<>();
        for (WebElement element : elements) {
            prices.add(PriceReader.read(element.getText()));
        }
        return prices;
    }

    public CheckoutCompletePage finish() {
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }
}