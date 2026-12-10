package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Selenium_13_Windows {
    WebDriver driver;

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_() {
        driver.get("https://automationfc.github.io/basic-form/index.html");

    }

    @Test

    public void TC_02_() {
        driver.get("");
    }

    @Test
    public void TC_03_() {
        driver.get("");
    }

    @Test
    public void TC_04_() {
        driver.get("");
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
