package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;

public class NavigationTest extends BaseWebTest {

    @Test(description = "Клик по пункту меню открывает карту осадков")
    public void shouldOpenPrecipitationMapFromMenu() {
        weatherPage.openCity("moscow");
        weatherPage.openPrecipitationMap();

        Assert.assertTrue(weatherPage.getCurrentUrl().contains("/maps/nowcast"), "Неверный URL");
    }
}
