package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.protocol.script.DedicatedWorkerRealmInfo;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Selenium_12_Popup {
    WebDriver driver;

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_() throws InterruptedException {
        driver.get("https://ngoaingu24h.vn/");

        By loginPopup = By.xpath("//h2[text()='Đăng nhập']/parent::div"); // Không dùng được element vì sẽ không tìm thấy, dùng By vì By chưa đi tìm element

        // Kiểm tra popup không hiển thị/ không xuất hiện ==> element =  0
        Assert.assertEquals(driver.findElements(loginPopup).size(),0);
        Assert.assertTrue(driver.findElements(loginPopup).isEmpty());

        // Click vào button Đăng nhập
        driver.findElement(By.xpath("//button[text()='Đăng nhập']")).click();
        Thread.sleep(1500);

        // Verify popup hiển thị
        Assert.assertTrue(driver.findElement(loginPopup).isDisplayed());

        driver.findElement(By.xpath("//form//button[text()='Đăng nhập']")).click();
        Thread.sleep(1500);

        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Tài khoản đăng nhập']/parent::div/following-sibling::div")).getText(),"Vui lòng nhập trường này!");
        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Mật khẩu']/parent::div/following-sibling::div")).getText(),"Vui lòng nhập trường này!");

        driver.findElement(By.cssSelector("button.close-btn")).click();
        Thread.sleep(1500);

        Assert.assertEquals(driver.findElements(loginPopup).size(),0);
    }

    @Test
    public void TC_02_() {

    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
