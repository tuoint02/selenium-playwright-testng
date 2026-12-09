package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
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
        // Switch vào iframe dùng webElement
        driver.switchTo().frame(driver.findElement(By.cssSelector("div.fb_iframe_widget iframe")));

        WebElement followerText = new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Giaosucan']/parent::div/following-sibling::span")));
        String follower = followerText.getText();
        System.out.println(follower);

        // Quay lại main check hiển thị button search
        driver.switchTo().defaultContent();
        Assert.assertTrue(driver.findElement(By.cssSelector("span.show-search")).isDisplayed());
    }

    @Test
    public void TC_02_() {
        driver.get("https://www.formsite.com/templates/education/campus-safety-survey/");

        By cookieButton = By.cssSelector("button.osano-cm-accept-all");
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Điều kiện Wait
        try {
            explicitWait.until(ExpectedConditions.visibilityOfElementLocated(cookieButton));

            // Close đi
            driver.findElement(cookieButton).click();
            // Popup không còn hiển thị
            explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(cookieButton));

        } catch (Exception e){
            System.out.println("Popup không hiển thị");
        }

        driver.findElement(By.cssSelector("div#imageTemplateContainer")).click();

        WebElement formIframe = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div#formTemplateContainer>iframe")));

        driver.switchTo().frame(formIframe);
        new Select(driver.findElement(By.cssSelector("select#RESULT_RadioButton-2"))).selectByVisibleText("Sophomore");
        new Select(driver.findElement(By.cssSelector("select#RESULT_RadioButton-3"))).selectByVisibleText("South Dorm");
        new Select(driver.findElement(By.cssSelector("select#RESULT_RadioButton-8"))).selectByVisibleText("Neutral");

        driver.findElement(By.cssSelector("input#FSsubmit")).click();
        Assert.assertEquals(driver.findElement(By.cssSelector("div.invalid_message")).getText(),"Please review the form and correct the highlighted items.");

        // Quay lại main
        driver.switchTo().defaultContent();

        driver.findElement(By.cssSelector("nav.header--desktop a.menu-item-login.fs-btn--transparent-white")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(By.cssSelector("button#login"))).click();

        Assert.assertEquals(driver.findElement(By.cssSelector("div#message-error")).getText(),"Username and password are both required.");
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
