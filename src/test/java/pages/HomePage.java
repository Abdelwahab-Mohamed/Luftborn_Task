package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By searchBox = By.id("gh-ac");
    private By searchButton = By.className("gh-search-button__wrap");
    private By logo = By.id("gh-logo");

    // Methods

    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

    public void searchForItem(String item) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox)
        );

        search.clear();
        search.sendKeys(item);

        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();
    }
}