package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import ru.mifi.testing.web.base.BaseWebTest;

public class MainPageTest extends BaseWebTest {

    @Test(description = "Главная страница открывается")
    public void shouldOpenMainPage() {
        weatherPage.open();
        Assert.assertTrue(weatherPage.getTitle().contains("Погода"), "Неверный title");
    }

    @Test(description = "Основные элементы главной страницы отображаются")
    public void shouldDisplayMainElements() {
        weatherPage.open();

        SoftAssert softly = new SoftAssert();
        softly.assertTrue(weatherPage.isSearchInputDisplayed(), "Нет строки поиска");
        softly.assertTrue(weatherPage.isCurrentCityDisplayed(), "Нет текущего города");
        softly.assertTrue(weatherPage.isHeaderMenuDisplayed(), "Нет меню");
        softly.assertTrue(weatherPage.isWeatherBlockDisplayed(), "Нет блока погоды");
        softly.assertTrue(weatherPage.isFooterDisplayed(), "Нет футера");
        softly.assertTrue(weatherPage.isFooterSeoTextDisplayed(), "Нет SEO-блока");
        softly.assertTrue(weatherPage.isFooterCopyrightDisplayed(), "Нет копирайта");
        softly.assertAll();
    }
}
