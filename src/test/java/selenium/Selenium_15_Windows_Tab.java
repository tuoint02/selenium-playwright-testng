package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.bidi.protocol.script.DedicatedWorkerRealmInfo;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class Selenium_15_Windows_Tab {
    WebDriver driver;

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_() throws InterruptedException {
        driver.get("https://automationfc.github.io/basic-form/index.html");

        // Lúc đang chỉ có duy nhất 1 tab thì lấy Window ID ra
        String githubWindowID = driver.getWindowHandle();

        driver.findElement(By.xpath("//a[text()='GOOGLE']")).click();
        // switchToWindowByID(githubWindowID); //  CÁCH 1: Switch bằng ID
        switchToWindowByTitle("Google"); // Cách 2: Switch bằng title

        String googleWindowID = driver.getWindowHandle();
        driver.findElement(By.cssSelector("textarea[name='q']")).sendKeys("Automation testing");

        //switchToWindowByID(googleWindowID); //  CÁCH 1: Switch bằng ID
        switchToWindowByTitle("Selenium WebDriver"); // Cách 2: Switch bằng title
        driver.findElement(By.xpath("//a[text()='FACEBOOK']")).click();

        switchToWindowByTitle("Facebook – log in or sign up");
        driver.findElement(By.xpath("//span[text()='Log in']")).click();
    }

    //  Hàm này dùng cho duy nhất 2 Tab hoặc Window thôi
    private void switchToWindowByID(String windowID) {
        Set<String> allWindowIDs = driver.getWindowHandles();
        for (String id : allWindowIDs){
            if (!id.equals(windowID)){
                driver.switchTo().window(id);
                break;
            }
        }
    }

    @Test

    public void TC_02_() throws InterruptedException {
        driver.get("http://live.techpanda.org/");
        driver.findElement(By.xpath("//a[text()='Mobile']")).click();
        driver.findElement(By.cssSelector("a[title='Xperia']~div>div.actions a.link-compare")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='The product Sony Xperia has been added to comparison list.']")).isDisplayed());
        driver.findElement(By.cssSelector("a[title='IPhone']~div>div.actions a.link-compare")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='The product IPhone has been added to comparison list.']")).isDisplayed());
        driver.findElement(By.cssSelector("a[title='Samsung Galaxy']~div>div.actions a.link-compare")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='The product Samsung Galaxy has been added to comparison list.']")).isDisplayed());
        driver.findElement(By.xpath("//button[@title='Compare']")).click();
        switchToWindowByTitle("Products Comparison List - Magento Commerce");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.page-title>h1")).getText(),"COMPARE PRODUCTS");
        driver.findElement(By.xpath("//button[@title='Close Window']")).click();
        switchToWindowByTitle("Mobile");

        driver.findElement(By.xpath("//a[text()='Clear All']")).click();

        // Switch vào Alert
        Alert alert = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());

        // Get text ra để verify text title của alert
        Assert.assertEquals(alert.getText(),"Are you sure you would like to remove all products from your comparison?");

        // Accept
        alert.accept();
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='The comparison list was cleared.']")).isDisplayed());
    }

    //  Hàm này dùng cho 2 Tab hoặc Window trở lên
    private void switchToWindowByTitle(String expectedTitle) throws InterruptedException {
        Set<String> allWindowIDs = driver.getWindowHandles();
        for (String id : allWindowIDs){
            driver.switchTo().window(id);
            Thread.sleep(1000);
            String actualTitle = driver.getTitle();
            if (actualTitle.equals(expectedTitle)){
                break;
            }
        }
    }

    //  Hàm này dùng để close tất cả Tab hoặc Window ngoại trừ tab chính
    private void closeAllWindowWithoutParent(String windowID) {
        Set<String> allWindowIDs = driver.getWindowHandles();
        for (String id : allWindowIDs){
            if (!id.equals(windowID)){
                driver.switchTo().window(id);
                driver.close();
            }
        }
        driver.switchTo().window(windowID);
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
