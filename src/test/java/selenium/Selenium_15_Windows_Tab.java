package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;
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
    public void TC_01_() {
        driver.get("https://automationfc.github.io/basic-form/index.html");

        String githubWindowID = driver.getWindowHandle();
        System.out.println("GithubWindows ID: " + githubWindowID);

        driver.findElement(By.xpath("//a[text()='GOOGLE']")).click();
        Set<String> allWindowIDs = driver.getWindowHandles();
        for (String windowID : allWindowIDs){
            if (!windowID.equals(githubWindowID)){
                System.out.println("Switch WindowsID:" + windowID);
                driver.switchTo().window(windowID);
            }
        }





        // Có từ selenium 3.x
        driver.getWindowHandle(); // Lấy ra windows ID của Tab hiện tại mà driver đang đứng
        driver.getWindowHandles(); // Lấy ra hết tất cả các windows ID của tất cả các tab đang có
        driver.switchTo().window(""); // Dùng để switch vào windows bất kỳ - tham số nhận vào là 1 windows ID

        // Có từ selenium 4.x
        driver.switchTo().newWindow(WindowType.TAB).get("https://google.com.vn");
        driver.switchTo().newWindow(WindowType.WINDOW).get("https://google.com.vn");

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
