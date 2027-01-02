package data;

import config.Config;
import org.testng.annotations.DataProvider;

import java.util.Map;

public class TestData {
    public static final String STANDARD_USER = "standard_user";
    public static final String PRODUCTS_URL = "inventory.html";

    public static final Map<String, Double> CATALOG = Map.of(
        "Sauce Labs Backpack", 29.99,
        "Sauce Labs Bike Light", 9.99,
        "Sauce Labs Bolt T-Shirt", 15.99,
        "Sauce Labs Fleece Jacket", 49.99,
        "Sauce Labs Onesie", 7.99,
        "Test.allTheThings() T-Shirt (Red)", 15.99
);

    @DataProvider(name = "loginErrors", parallel = true)
    public static Object[][] loginErrors() {
        return new Object[][]{
                {"", "", "Epic sadface: Username is required"},
                {STANDARD_USER, "", "Epic sadface: Password is required"},
                {STANDARD_USER, "wrong_pass", "Epic sadface: Username and password do not match any user in this service"},
                {"locked_out_user", Config.PASSWORD, "Epic sadface: Sorry, this user has been locked out."}
        };
    }

}