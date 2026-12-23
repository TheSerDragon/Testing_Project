package ru.mifi.testing.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class SearchPage extends BasePage {

    private final By searchBar = AppiumBy.androidUIAutomator(
            "new UiSelector().textStartsWith(\"Search Wikipedia\")");

    public SearchPage(AndroidDriver driver, Duration timeout, String appPackage) {
        super(driver, timeout, appPackage);
    }

    public void search(String query) {
        By input = id("search_src_text");
        wait.until(d -> !d.findElements(input).isEmpty()
                || !d.findElements(searchBar).isEmpty());
        if (driver.findElements(input).isEmpty()) {
            click(searchBar);
        }
        visible(input).sendKeys(query);
    }

    /** Ждёт, пока в выдаче появится текст запроса. */
    public void waitForResults(String query) {
        wait.ignoring(StaleElementReferenceException.class).until(d -> resultTexts().stream()
                .map(WebElement::getText)
                .collect(Collectors.toList())
                .stream()
                .anyMatch(t -> t.toLowerCase().contains(query.toLowerCase())));
    }

    public void openResult(String title) {
        wait.ignoring(StaleElementReferenceException.class).until(d -> {
            for (WebElement item : resultTexts()) {
                if (item.getText().equals(title)) {
                    item.click();
                    return true;
                }
            }
            return false;
        });
    }

    private List<WebElement> resultTexts() {
        return driver.findElements(By.xpath("//*[@resource-id='"
                + resourceId("fragment_search_results") + "']//android.widget.TextView"));
    }
}