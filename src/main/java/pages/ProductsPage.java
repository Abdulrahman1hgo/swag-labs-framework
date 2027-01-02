package pages;

import model.Product;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utils.PriceReader;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    private By productCard = By.cssSelector("[data-test='inventory-item']");
    private By productName = By.cssSelector("[data-test='inventory-item-name']");
    private By productPrice = By.cssSelector("[data-test='inventory-item-price']");
    private By sortDropDown = By.cssSelector("[data-test='product-sort-container']");
    private By cardButton = By.tagName("button");
    private By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private By productImage = By.tagName("img");
    private By cartLink = By.cssSelector("[data-test='shopping-cart-link']");


    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public List<Product> getProducts() {
        List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCard));
        List<Product> products = new ArrayList<>();

        for (WebElement card : cards) {
            String name = card.findElement(productName).getText();
            double price = PriceReader.read(card.findElement(productPrice).getText());
            products.add(new Product(name, price));
        }
        return products;
    }

    public void sortBy(String visibleText) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortDropDown));
        new Select(dropdown).selectByVisibleText(visibleText);
    }

    public ProductsPage addToCart(String name) {
        List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCard));

        for (WebElement card : cards) {
            if (card.findElement(productName).getText().equals(name)) {
                card.findElement(cardButton).click();
                return this;
            }
        }
        throw new IllegalStateException("product not found: " + name);
    }

    public int getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(cartBadge);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText());
    }

    public List<String> getImageSources() {
        List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCard));
        List<String> sources = new ArrayList<>();
        for (WebElement card : cards) {
            sources.add(card.findElement(productImage).getDomProperty("src"));
        }
        return sources;
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public String getUrl() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productCard));
        return driver.getCurrentUrl();
    }
}
