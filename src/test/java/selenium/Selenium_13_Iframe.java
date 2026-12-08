package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Selenium_13_Iframe {
    WebDriver driver;

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_() {
        driver.get("https://www.giaosucan.com/");

        // Switch vào iframe dùng index (bắt đầu từ 0)
        driver.switchTo().frame(0);

        // Switch vào iframe dùng name/ id nhưng phải là duy nhất
        driver.switchTo().frame("");

        // Switch vào iframe dùng webElement
        driver.switchTo().frame(driver.findElement(By.cssSelector("div.fb_iframe_widget iframe")));

        driver.switchTo().defaultContent();

        driver.switchTo().parentFrame();

        driver.findElement(By.xpath("//span[text()='Giaosucan']"));

    }

    @Test
    public void TC_02_() {

    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
