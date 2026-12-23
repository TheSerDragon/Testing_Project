package ru.mifi.testing.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object Яндекс.Погоды.
 * Классы сайта содержат хэш сборки (__1OW18), поэтому ищем по неизменяемой части имени.
 */
public class WeatherPage extends BasePage {

    private final String baseUrl;

    private final By searchInput = By.cssSelector("input[type='search']");
    private final By currentCity = By.cssSelector("span[class*='Suggest_placeholder']");
    private final By headerMenu = By.cssSelector("a[role='menuitem']");
    private final By precipitationMapLink =
            By.cssSelector("a[role='menuitem'][href*='/maps/nowcast']");
    private final By weatherBlock = By.cssSelector("p[class*='AppFactTemperature_content']");
    private final By footer = By.cssSelector("footer[class*='AppFooter']");
    private final By footerSeoText = By.cssSelector("div[class*='seoAbout']");
    private final By footerCopyright = By.cssSelector("p[class*='AppFooterCopyright']");

    public WeatherPage(WebDriver driver, Duration timeout, String baseUrl) {
        super(driver, timeout);
        this.baseUrl = baseUrl;
    }

    public void open() {
        load(baseUrl);
    }

    public void openCity(String citySlug) {
        load(baseUrl + "/ru/" + citySlug);
    }

    private void load(String url) {
        driver.get(url);
        if (driver.getCurrentUrl().contains("showcaptcha")) {
            throw new IllegalStateException("Яндекс показал капчу, повторите запуск позже");
        }
    }

    /** Реальный клик по пункту меню; учитывает открытие в новой вкладке. */
    public void openPrecipitationMap() {
        int tabs = driver.getWindowHandles().size();
        String startUrl = driver.getCurrentUrl();
        wait.until(d -> d.findElements(precipitationMapLink).stream()
                        .filter(e -> e.isDisplayed() && e.isEnabled())
                        .findFirst()
                        .orElse(null))
                .click();
        wait.until(d -> d.getWindowHandles().size() > tabs || !d.getCurrentUrl().equals(startUrl));
        List<String> handles = new ArrayList<>(driver.getWindowHandles());
        if (handles.size() > tabs) {
            driver.switchTo().window(handles.get(handles.size() - 1));
        }
        wait.until(ExpectedConditions.urlContains("/maps/nowcast"));
    }

    public String getCurrentCity() {
        return visible(currentCity).getText().trim();
    }

    public boolean isHeaderMenuDisplayed() {
        try {
            return wait.until(d -> d.findElements(headerMenu).stream()
                    .anyMatch(e -> e.isDisplayed()));
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public boolean isSearchInputDisplayed() { return isVisible(searchInput); }
    public boolean isCurrentCityDisplayed() { return isVisible(currentCity); }
    public boolean isWeatherBlockDisplayed() { return isVisible(weatherBlock); }
    public boolean isFooterDisplayed() { return isVisible(footer); }
    public boolean isFooterSeoTextDisplayed() { return isVisible(footerSeoText); }
    public boolean isFooterCopyrightDisplayed() { return isVisible(footerCopyright); }
}
