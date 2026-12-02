package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.DataInput;
import java.time.Duration;

public class Selenium_12_Popup {
    WebDriver driver;

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();

    }

    @Test
    public void TC_01_Fix_Popup_ImplicitlyWait() throws InterruptedException {
        // Case này dùng implicitlyWait để chạy thành công nhưng tỷ lệ pass cũng không cao
        driver.get("https://ngoaingu24h.vn/");

        // implicitlyWait này chỉ dùng cho việc tìm element
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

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
    public void TC_02_Fix_Popup_Explicit() {
        // Cách này sẽ chạy nhanh hơn và tính chất ổn định cao hơn - Dùng ExplicitWait
        driver.get("https://ngoaingu24h.vn/");

        By loginPopup = By.xpath("//h2[text()='Đăng nhập']/parent::div");

        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Chờ cho element (Popup) không hiển thị
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(loginPopup));

        // Chờ và Click vào button Đăng nhập
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Đăng nhập']"))).click();

        // Chờ cho element (Popup) hiển thị
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(loginPopup));

        driver.findElement(By.xpath("//form//button[text()='Đăng nhập']")).click();

        // Chờ message lỗi hiển thị
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Tài khoản đăng nhập']/parent::div/following-sibling::div")));

        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Tài khoản đăng nhập']/parent::div/following-sibling::div")).getText(),"Vui lòng nhập trường này!");
        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Mật khẩu']/parent::div/following-sibling::div")).getText(),"Vui lòng nhập trường này!");

        driver.findElement(By.cssSelector("button.close-btn")).click();

        // Chờ cho element (Popup) không hiển thị
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(loginPopup));

    }

    @Test
    public void TC_03_Random_Popup_Implicit() throws InterruptedException {
        // Dùng implicitlyWait
        driver.get("https://www.fahasa.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        // Random: 2 trường hợp
        // 1- Nếu nó hiển thị thì đọc nội dung trong popup rồi close đi, sau đó qua step tiếp theo
        // 2- Nếu nó không hiển thị thì qua step tiếp theo

        By marketingPopup = By.cssSelector("div.brz-container picture");

        if (driver.findElements(marketingPopup).size() > 0 && driver.findElements(marketingPopup).getFirst().isDisplayed()){
            // Tương tác lên popup
            System.out.println(driver.findElement(By.cssSelector("div.brz-container picture>img")).getDomProperty("src"));

            // Close đi
            driver.findElement(By.cssSelector("div[aria-label='Close popup']")).click();
            // Popup đã close
            Assert.assertEquals(driver.findElements(marketingPopup).size(),0);
        }

        // Step tiếp theo: Nhập tìm kiếm bất kỳ, sau đó verify kết quả tìm kiếm
        driver.findElement(By.cssSelector("input#search_desktop")).sendKeys("Saikyo Jump");
        driver.findElement(By.cssSelector("span.button-search")).click();
        Thread.sleep(2000);
        Assert.assertEquals(driver.findElement(By.cssSelector("div.search-term-text")).getText(),"Saikyo Jump (2 kết quả)");
    }

    @Test
    public void TC_04_() {
        // Dùng ExplicitWait
        driver.get("https://www.fahasa.com/");
    }

    @Test
    public void TC_05_() {
        // Dùng implicitlyWait
        driver.get("https://vnk.edu.vn/");
    }

    @Test
    public void TC_06_() {
        // Dùng ExplicitWait
        driver.get("https://vnk.edu.vn/");
    }

    @Test
    public void TC_07_() {
        // Dùng implicitlyWait
        driver.get("https://tiki.vn/");
    }

    @Test
    public void TC_08_() {
        // Dùng ExplicitWait
        driver.get("https://tiki.vn/");
    }

    @Test
    public void TC_09_() {
        // Dùng implicitlyWait
        driver.get("https://jtexpress.vn/vi");
    }

    @Test
    public void TC_10_() {
        // Dùng ExplicitWait
        driver.get("https://jtexpress.vn/vi");
    }

    @Test
    public void TC_11_() {
        // Dùng implicitlyWait
        driver.get("https://www.kmplayer.com/home");
    }

    @Test
    public void TC_12_() {
        // Dùng ExplicitWait
        driver.get("https://www.kmplayer.com/home");
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
