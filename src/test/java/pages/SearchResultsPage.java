package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class SearchResultsPage {

    private WebDriver driver;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    private By resultsHeader = By.cssSelector("h1.srp-controls__count-heading");
    private String transmissionOptionXpath = "//span[text()='Transmission']/ancestor::div[contains(@class,'x-refine__main')]//span[text()='%s']";
    public int getResultsCount() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String headerText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(resultsHeader)
        ).getText();

        System.out.println("Header text: " + headerText);

        // Extract first number only
        String firstNumber = headerText.split(" ")[0];

        // Remove commas if exist
        firstNumber = firstNumber.replace(",", "");

        return Integer.parseInt(firstNumber);
    }
    public void applyTransmissionFilter(String transmissionType) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By filterLocator = By.xpath(
                "//div[contains(.,'Transmission')]//span[contains(text(),'"
                        + transmissionType + "')]"
        );

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(filterLocator)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);

        element.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(resultsHeader));
    }
}