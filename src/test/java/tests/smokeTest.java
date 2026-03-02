package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;
import utils.JsonDataReader;

public class smokeTest extends BaseTest {

    @Test
    public void verifyHomePageLoadedAndSearchAndFilter() {

        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(),
                "Home page logo is not displayed!");

        String searchItem = JsonDataReader.getValue("searchItem");
        homePage.searchForItem(searchItem);

        SearchResultsPage resultsPage = new SearchResultsPage(driver);

        int resultsCount = resultsPage.getResultsCount();
        System.out.println("Number of search results: " + resultsCount);
        Assert.assertTrue(resultsCount > 0, "No search results found!");

        String transmission = JsonDataReader.getValue("transmissionFilter");
        resultsPage.applyTransmissionFilter(transmission);

        // assert the URL contains filter
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("Transmission=" + transmission),
                "Filter '" + transmission + "' not applied!");
    }
}