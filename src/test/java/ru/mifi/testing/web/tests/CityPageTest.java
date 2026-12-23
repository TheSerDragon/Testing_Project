package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;

public class CityPageTest extends BaseWebTest {

    @DataProvider(name = "cities")
    public Object[][] cities() {
        return new Object[][]{
                {"moscow", "Москва"},
                {"saint-petersburg", "Санкт-Петербург"},
                {"kazan", "Казань"}
        };
    }

    @Test(dataProvider = "cities", description = "Страница города открывается по URL")
    public void shouldOpenCityPage(String slug, String cityName) {
        weatherPage.openCity(slug);

        Assert.assertTrue(weatherPage.getCurrentUrl().contains("/ru/" + slug), "Неверный URL");
        Assert.assertEquals(weatherPage.getCurrentCity(), cityName, "Неверный город");
    }
}
