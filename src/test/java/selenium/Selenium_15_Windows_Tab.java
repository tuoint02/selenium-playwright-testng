package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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
    public void TC_01_() throws InterruptedException {
        driver.get("https://automationfc.github.io/basic-form/index.html");

        // Lúc đang chỉ có duy nhất 1 tab thì lấy Window ID ra
        String githubWindowID = driver.getWindowHandle();
        System.out.println("Github Windows ID: " + githubWindowID);
        System.out.println("Current Tittle - GitHub: " + driver.getTitle());

        driver.findElement(By.xpath("//a[text()='GOOGLE']")).click();

        switchToWindowByID(githubWindowID);

        String googleWindowID = driver.getWindowHandle();
        System.out.println("Google Windows ID: " + googleWindowID);
        System.out.println("Current Tittle - Google: " + driver.getTitle());

        // Đã qua Google Tab
        driver.findElement(By.cssSelector("textarea[name='q']")).sendKeys("Automation testing");

        // Chỉ có 2 Tab
        switchToWindowByID(googleWindowID);
        System.out.println("Current Tittle - GitHub: " + driver.getTitle());



        driver.findElement(By.xpath("//a[text()='FACEBOOK']")).click();
        System.out.println("Current Tittle - GitHub: " + driver.getTitle());

        switchToWindowByTitle("Facebook – log in or sign up");

        // Đã qua Facebook Tab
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

    //  Hàm này dùng cho 2 Tab hoặc Window trở lên
    private void switchToWindowByTitle(String expectedTitle) throws InterruptedException {
        Set<String> allWindowIDs = driver.getWindowHandles();
        for (String id : allWindowIDs){
            // Cho switch vaof từng Tab
            driver.switchTo().window(id);
            Thread.sleep(1000);
            String actualTitle = driver.getTitle();
            System.out.println("Actual Title" + actualTitle);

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
