package ru.mifi.testing.mobile.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.mifi.testing.mobile.pages.ArticlePage;
import ru.mifi.testing.mobile.pages.MainPage;
import ru.mifi.testing.mobile.pages.SearchPage;
import ru.mifi.testing.utils.Config;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;
import java.time.Duration;

/** Жизненный цикл Appium-сессии и создание страниц. */
public abstract class BaseMobileTest {

    private static final Config CONFIG = new Config("mobile-test.properties");

    private AndroidDriver driver;
    protected MainPage mainPage;
    protected SearchPage searchPage;
    protected ArticlePage articlePage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws MalformedURLException {
        String appPackage = CONFIG.get("mobile.appPackage");
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(CONFIG.get("mobile.deviceName"))
                .setAppPackage(appPackage)
                .setAppActivity(CONFIG.get("mobile.appActivity"))
                .setNoReset(Boolean.parseBoolean(CONFIG.get("mobile.noReset", "false")))
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(
                        Long.parseLong(CONFIG.get("mobile.newCommandTimeout", "180"))));

        String version = CONFIG.get("mobile.platformVersion", "");
        if (!version.isEmpty()) {
            options.setPlatformVersion(version);
        }
        String app = CONFIG.get("mobile.app", "");
        if (!app.isEmpty()) {
            options.setApp(Paths.get(app).toAbsolutePath().toString());
        }

        driver = new AndroidDriver(new URL(CONFIG.get("mobile.appium.server.url")), options);

        Duration timeout = Duration.ofSeconds(Long.parseLong(CONFIG.get("mobile.timeout.seconds", "20")));
        mainPage = new MainPage(driver, timeout, appPackage);
        searchPage = new SearchPage(driver, timeout, appPackage);
        articlePage = new ArticlePage(driver, timeout, appPackage);

        mainPage.skipOnboardingIfPresent();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
