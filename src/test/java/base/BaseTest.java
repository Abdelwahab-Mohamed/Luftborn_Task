package base;

import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.initDriver();
        driver.get(ConfigReader.getProperty("baseUrl"));
    }

   @AfterMethod
    public void tearDown() {

        try {
            Thread.sleep(5000); // wait 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        DriverFactory.quitDriver();
    }
}