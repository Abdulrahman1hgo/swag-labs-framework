package tests;

import base.BaseTest;
import data.TestData;
import model.Product;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;

import java.util.List;

public class ProductsTest extends BaseTest {

    @Test(groups = "smoke", description = "Every product has the signed-off price")
    public void catalogMatches() {
        List<Product> products = new LoginPage(getDriver()).loginAs(TestData.STANDARD_USER).getProducts();

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(products.size(), TestData.CATALOG.size(), "Wrong number of products");
        for (Product product : products) {
            Double actualPrice = product.getPrice();
            Double expectedPrice = TestData.CATALOG.get(product.getName());
            soft.assertEquals(actualPrice, expectedPrice, "Wrong price for " + product.getName());
        }
        soft.assertAll();
    }
}