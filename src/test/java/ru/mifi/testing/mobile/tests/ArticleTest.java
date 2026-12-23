package ru.mifi.testing.mobile.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;

public class ArticleTest extends BaseMobileTest {

    private static final String TITLE = "Selenium (software)";

    @Test(description = "Открывается статья с ожидаемым заголовком")
    public void shouldOpenArticleWithExpectedTitle() {
        openContentsOfArticle();
        Assert.assertEquals(articlePage.getTitleFromContents(), TITLE, "Неверный заголовок");
    }

    @Test(description = "В оглавлении статьи есть основные разделы")
    public void shouldContainMainSections() {
        openContentsOfArticle();
        Assert.assertTrue(articlePage.hasSection("History"), "Нет раздела History");
        Assert.assertTrue(articlePage.hasSection("References"), "Нет раздела References");
    }

    private void openContentsOfArticle() {
        mainPage.openSearch();
        searchPage.search(TITLE);
        searchPage.waitForResults(TITLE);
        searchPage.openResult(TITLE);
        articlePage.closePopupsIfPresent();
        articlePage.openContents();
    }
}