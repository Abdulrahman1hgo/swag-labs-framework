package base;

import config.Config;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    private WebDriver createDriver() {
        switch (Config.browser()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if (Config.headless()) {
                    chromeOptions.addArguments("--headless=new");
                }
                return new ChromeDriver(chromeOptions);
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if (Config.headless()) {
                    edgeOptions.addArguments("--headless=new");
                }
                return new EdgeDriver(edgeOptions);
            default:
                throw new IllegalArgumentException("Unknown browser: " + Config.browser());
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DRIVER.set(createDriver());
        getDriver().manage().window().setSize(new Dimension(1920, 1080));
        getDriver().get(Config.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            DRIVER.remove();
        }
    }
}