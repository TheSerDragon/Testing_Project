package ru.mifi.testing.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.time.Duration;

public class ArticlePage extends BasePage {

    public ArticlePage(AndroidDriver driver, Duration timeout, String appPackage) {
        super(driver, timeout, appPackage);
    }

    public void closePopupsIfPresent() {
        clickIfAppears(AppiumBy.androidUIAutomator("new UiSelector().text(\"Got it\")"),
                Duration.ofSeconds(3));
    }

    public void openContents() {
        click(id("page_contents"));
    }

    /** Название статьи стоит первым пунктом оглавления. */
    public String getTitleFromContents() {
        return visible(id("page_toc_item_text")).getText();
    }

    public boolean hasSection(String section) {
        By item = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\""
                + resourceId("page_toc_item_text") + "\").text(\"" + section + "\")");
        return isVisible(item);
    }
}