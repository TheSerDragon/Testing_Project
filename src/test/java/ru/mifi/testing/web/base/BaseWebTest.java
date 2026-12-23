package ru.mifi.testing.web.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.mifi.testing.utils.Config;
import ru.mifi.testing.web.pages.WeatherPage;

import java.time.Duration;

/** Жизненный цикл браузера: отдельная сессия на каждый тест. */
public abstract class BaseWebTest {

    private static final Config CONFIG = new Config("web-test.properties");

    private WebDriver driver;
    protected WeatherPage weatherPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = createDriver(CONFIG.get("browser", "chrome"),
                Boolean.parseBoolean(CONFIG.get("headless", "false")));
        driver.manage().window().maximize();
        Duration timeout = Duration.ofSeconds(Long.parseLong(CONFIG.get("timeout.seconds", "15")));
        weatherPage = new WeatherPage(driver, timeout, CONFIG.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private WebDriver createDriver(String browser, boolean headless) {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chrome = new ChromeOptions();
                if (headless) {
                    chrome.addArguments("--headless=new");
                }
                return new ChromeDriver(chrome);
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefox = new FirefoxOptions();
                if (headless) {
                    firefox.addArguments("-headless");
                }
                return new FirefoxDriver(firefox);
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edge = new EdgeOptions();
                if (headless) {
                    edge.addArguments("--headless=new");
                }
                return new EdgeDriver(edge);
            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }
    }
}
