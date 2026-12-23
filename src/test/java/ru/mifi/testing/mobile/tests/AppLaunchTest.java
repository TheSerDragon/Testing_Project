package ru.mifi.testing.mobile.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;

public class AppLaunchTest extends BaseMobileTest {

    @Test(description = "Приложение открывает главный экран")
    public void shouldOpenMainScreen() {
        Assert.assertTrue(mainPage.isOpened(), "Главный экран не открыт");
    }
}
