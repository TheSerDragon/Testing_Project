package ru.mifi.testing.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.time.Duration;

public class MainPage extends BasePage {

    private final By forwardButton = AppiumBy.accessibilityId("Forward");
    private final By lastStepButton = AppiumBy.androidUIAutomator(
            "new UiSelector().textMatches(\"(?i)(get started|done|continue|skip|accept|got it)\")");
    private final By searchTab = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Search\")");

    public MainPage(AndroidDriver driver, Duration timeout, String appPackage) {
        super(driver, timeout, appPackage);
    }

    /** Листает приветствие, пока не появится нижнее меню. */
    public void skipOnboardingIfPresent() {
        By navBar = id("main_nav_bar");
        for (int step = 0; step < 15; step++) {
            wait.until(d -> !d.findElements(navBar).isEmpty()
                    || !d.findElements(forwardButton).isEmpty()
                    || !d.findElements(lastStepButton).isEmpty());
            if (!driver.findElements(navBar).isEmpty()) {
                return;
            }
            clickIfAppears(forwardButton, Duration.ofSeconds(1));
            clickIfAppears(lastStepButton, Duration.ofSeconds(1));
        }
    }

    public boolean isOpened() {
        return isVisible(id("main_nav_bar"));
    }

    public void openSearch() {
        click(searchTab);
    }
}