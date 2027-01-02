package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private By itemName = By.cssSelector("[data-test='inventory-item-name']");
    private By checkoutButton = By.id("checkout");
    private By cartItem = By.cssSelector("[data-test='inventory-item']");
    private By removeButton = By.tagName("button");
    private By continueShoppingButton = By.id("continue-shopping");


    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getItemNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButton));
        List<String> names = new ArrayList<>();
        for (WebElement item : driver.findElements(itemName)) {
            names.add(item.getText());
        }
        return names;
    }

    public CartPage remove(String name) {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItem));
        for (WebElement item : items) {
            if (item.findElement(itemName).getText().equals(name)) {
                item.findElement(removeButton).click();
                return this;
            }
        }
        throw new IllegalArgumentException("Item not in cart: " + name);
    }

    public CheckoutInfoPage checkout() {
        click(checkoutButton);
        return new CheckoutInfoPage(driver);
    }

    public ProductsPage continueShopping() {
        click(continueShoppingButton);
        return new ProductsPage(driver);
    }
}
