package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.latest.network.model.DataReceived;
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
    public void TC_04_Random_Popup_Explicit() {
        // Dùng ExplicitWait
        driver.get("https://www.fahasa.com/");
        By marketingPopup = By.cssSelector("div.brz-container picture");
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Điều kiện Wait
        try {
            explicitWait.until(ExpectedConditions.visibilityOfElementLocated(marketingPopup));

            // Close đi
            driver.findElement(By.cssSelector("div[aria-label='Close popup']")).click();
            // Popup không còn hiển thị
            explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(marketingPopup));

        } catch (Exception e){
            System.out.println("Popup không hiển thị");
        }

        // Step tiếp theo: Nhập tìm kiếm bất kỳ, sau đó verify kết quả tìm kiếm
        driver.findElement(By.cssSelector("input#search_desktop")).sendKeys("Saikyo Jump");
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.button-search"))).click();

        // Wait icon loading biến mất
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.loadingSearch")));

        // Wait và Verify text
        Assert.assertTrue(explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("div.search-term-text"),"Saikyo Jump (2 kết quả)")));

    }

    @Test
    public void TC_05_Random_Popup_Implicit() throws InterruptedException {
        // Dùng implicitlyWait
        driver.get("https://vnk.edu.vn/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        By makertingPopup = By.cssSelector("div.pum-content");
        if (driver.findElements(makertingPopup).size() > 0 && driver.findElements(makertingPopup).getFirst().isDisplayed()) {
            System.out.println(driver.findElement(By.cssSelector("img.aligncenter")).getDomProperty("srcset"));
            Thread.sleep(1500);
            driver.findElement(By.cssSelector("button.pum-close")).click();
            Thread.sleep(1500);
          //  Assert.assertEquals(driver.findElements(makertingPopup).size(),0);
        }


        driver.findElement(By.xpath("//a[text()='Lịch khai giảng']")).click();
        Thread.sleep(1500);
        Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Lịch khai giảng trung tâm VNK EDU']")).getText(),"Lịch Khai Giảng Trung Tâm VNK EDU");

    }

    @Test
    public void TC_06_Random_Popup_Explicit() {
        // Dùng ExplicitWait
        driver.get("https://vnk.edu.vn/");
        By makertingPopup = By.cssSelector("div.pum-content");
        WebDriverWait explicitWait = new WebDriverWait(driver,Duration.ofSeconds(10));
        try {
            explicitWait.until(ExpectedConditions.visibilityOfElementLocated(makertingPopup));
            driver.findElement(By.cssSelector("button.pum-close")).click();
            explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(makertingPopup));
        }catch (Exception e){
            System.out.println("Popup không hiển thị");
        }

        driver.findElement(By.xpath("//a[text()='Lịch khai giảng']")).click();
        Assert.assertTrue(explicitWait.until(ExpectedConditions.textToBe(By.xpath("//h1[text()='Lịch khai giảng trung tâm VNK EDU']"),"Lịch Khai Giảng Trung Tâm VNK EDU")));
    }

    @Test
    public void TC_07_Random_Popup_Implicit() throws InterruptedException {
        // Dùng implicitlyWait
        driver.get("https://tiki.vn/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        By marketingPopup = By.cssSelector("div.sc-cbd12f50-2");
        if (driver.findElements(marketingPopup).size() > 0 && driver.findElements(marketingPopup).getFirst().isDisplayed()){
            System.out.println(driver.findElement(By.xpath("//img[contains(@srcset,'5beb52fdf553eebda020781344861c9a')]")).getDomProperty("srcset"));
            Thread.sleep(1500);
            driver.findElement(By.cssSelector("img[alt='close-icon']")).click();
            Thread.sleep(1500);
        }
    }

    @Test
    public void TC_08_Random_Popup_Explicit() {
        // Dùng ExplicitWait
        driver.get("https://tiki.vn/");
        By marketingPopup = By.cssSelector("div.sc-cbd12f50-2");
        WebDriverWait expliciticWait = new WebDriverWait(driver,Duration.ofSeconds(10));
        try {
            expliciticWait.until(ExpectedConditions.visibilityOfElementLocated(marketingPopup));
            driver.findElement(By.cssSelector("img[alt='close-icon']")).click();
            expliciticWait.until(ExpectedConditions.invisibilityOfElementLocated(marketingPopup));
        }catch (Exception e){
            System.out.println("Popup không hiển thị");
        }
    }

    @Test
    public void TC_09_Random_Popup_Implicit() throws InterruptedException {
        // Dùng implicitlyWait
        driver.get("https://jtexpress.vn/vi");
        By authenticPopup = By.xpath("//div[@class='inline-block w-full max-w-xl p-4 my-20 overflow-hidden text-left transition-all transform bg-white rounded-lg shadow-xl 2xl:max-w-2xl']");
        Assert.assertEquals(driver.findElements(authenticPopup).size(), 0);
        Assert.assertTrue(driver.findElements(authenticPopup).isEmpty());
        driver.findElement(By.xpath("//input[@name='billcode']")).sendKeys("123456789");
        driver.findElement(By.xpath("//button[@class='w-full lg:w-[180px] mr-0 lg:mr-2 bg-[#FF0000] h-[45px] rounded-[2px] text-white']")).click();
        Thread.sleep(1500);
        Assert.assertTrue(driver.findElement(authenticPopup).isDisplayed());
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@id='cellphone']")).sendKeys("1234");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("button.btn-verify")).click();
    }

    @Test
    public void TC_10_Random_Popup_Explicit() {
        // Dùng ExplicitWait
        driver.get("https://jtexpress.vn/vi");
        By authenticPopup = By.xpath("//div[@class='inline-block w-full max-w-xl p-4 my-20 overflow-hidden text-left transition-all transform bg-white rounded-lg shadow-xl 2xl:max-w-2xl']");
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(authenticPopup));
        driver.findElement(By.xpath("//input[@name='billcode']")).sendKeys("123456789");
        driver.findElement(By.xpath("//button[@class='w-full lg:w-[180px] mr-0 lg:mr-2 bg-[#FF0000] h-[45px] rounded-[2px] text-white']")).click();
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(authenticPopup));
        driver.findElement(By.xpath("//input[@id='cellphone']")).sendKeys("1234");
        driver.findElement(By.cssSelector("button.btn-verify")).click();
    }

    @Test
    public void TC_11_Random_Popup_Implicit() {
        // Dùng implicitlyWait
        driver.get("https://www.kmplayer.com/home");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        By marketingPopup = By.cssSelector("div.pop-container");
        if (driver.findElements(marketingPopup).size() > 0 && driver.findElements(marketingPopup).getFirst().isDisplayed()){
            driver.findElement(By.cssSelector("span.close_icon")).click();
        }
    }

    @Test
    public void TC_12_Random_Popup_Explicit() {
        // Dùng ExplicitWait
        driver.get("https://www.kmplayer.com/home");
        By marketingPopup = By.cssSelector("div.pop-container");
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            explicitWait.until(ExpectedConditions.visibilityOfElementLocated(marketingPopup));
            driver.findElement(By.cssSelector("span.close_icon")).click();
            explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(marketingPopup));
        }catch (Exception e){
            System.out.println("Popup không hiển thị");
        }
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
