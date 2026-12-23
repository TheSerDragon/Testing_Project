package ru.mifi.testing.mobile.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;

public class SearchTest extends BaseMobileTest {

    @DataProvider(name = "queries")
    public Object[][] queries() {
        return new Object[][]{{"Java"}, {"Selenium"}, {"Android"}};
    }

    @Test(dataProvider = "queries", description = "В выдаче есть статья по запросу")
    public void shouldFindArticles(String query) {
        mainPage.openSearch();
        searchPage.search(query);
        // падает по таймауту, если подходящего заголовка нет
        searchPage.waitForResults(query);
    }
}
