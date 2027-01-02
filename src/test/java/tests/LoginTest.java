package tests;

import base.BaseTest;
import data.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(groups = "smoke", description = "Valid user reaches the products page")
    public void validLogin() {
        String url = new LoginPage(getDriver()).loginAs(TestData.STANDARD_USER).getUrl();
        Assert.assertTrue(url.contains(TestData.PRODUCTS_URL), "Wrong page after login: " + url);
    }

    @Test(groups = "regression", description = "Wrong login shows the right error",
            dataProvider = "loginErrors", dataProviderClass = TestData.class)
    public void loginErrors(String user, String password, String expectedError) {
        String actualError = new LoginPage(getDriver()).loginExpectingError(user, password);
        Assert.assertEquals(actualError, expectedError, "Wrong login error");
    }
}