package ru.mifi.testing.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Общие ожидания и действия для мобильных экранов. */
public abstract class BasePage {

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;
    private final String appPackage;

    protected BasePage(AndroidDriver driver, Duration timeout, String appPackage) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
        this.appPackage = appPackage;
    }

    protected By id(String name) {
        return By.id(resourceId(name));
    }

    protected String resourceId(String name) {
        return appPackage + ":id/" + name;
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected boolean isVisible(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void clickIfAppears(By locator, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout)
                    .until(ExpectedConditions.elementToBeClickable(locator))
                    .click();
        } catch (TimeoutException ignored) {
            // элемент необязательный: всплывающее окно могло не появиться
        }
    }
}
