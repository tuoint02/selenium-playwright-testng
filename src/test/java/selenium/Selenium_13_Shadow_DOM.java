package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import javax.swing.text.Element;
import java.time.Duration;
import java.util.List;

public class Selenium_13_Shadow_DOM {
    WebDriver driver;

    @BeforeClass
    public void beforeClass(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void TC_01_() {
        driver.get("https://automationfc.github.io/shadow-dom");

        // Main
        String linkText = driver.findElement(By.xpath("//a[text()='scroll.html']")).getText();
        System.out.println(linkText);

        //  Shadow 1
        WebElement shadowhost = driver.findElement(By.cssSelector("div#shadow_host"));
        SearchContext shadowRoot = shadowhost.getShadowRoot();

        String nestedText = shadowRoot.findElement(By.cssSelector("a[href='scroll.html']")).getText();
        System.out.println(nestedText);

        //  Shadow 2
        WebElement nestedShadowHost = shadowRoot.findElement(By.cssSelector("div#nested_shadow_host"));
        SearchContext nestedShadowRoot = nestedShadowHost.getShadowRoot();

        // nested text
        System.out.println(nestedShadowRoot.findElement(By.cssSelector("div#nested_shadow_content>div")).getText());

        // some text
        System.out.println(shadowRoot.findElement(By.cssSelector("span#shadow_content>span.info")).getText());

        // scroll.html
        System.out.println(driver.findElement(By.xpath("//a[text()='scroll.html']")).getText());

        Assert.assertFalse(shadowRoot.findElement(By.cssSelector("input[type='checkbox']")).isSelected());
    }

    @Test
    public void TC_02_() {
        driver.get("https://shop.polymer-project.org/");

        WebElement shopAppElement = driver.findElement(By.xpath("//shop-app"));
        SearchContext shopAppShadowRoot = shopAppElement.getShadowRoot();

        WebElement shopHomeElement = shopAppShadowRoot.findElement(By.cssSelector("shop-home.iron-selected"));
        SearchContext shopHomeShadowRoot = shopHomeElement.getShadowRoot();

        List<WebElement> shopNowButtons = shopHomeShadowRoot.findElements(By.cssSelector("div.item>shop-button>a"));
        System.out.println("Button: " + shopNowButtons.size());

        shopHomeShadowRoot.findElement(By.cssSelector("div.item>shop-button>a[aria-label=\"Men's Outerwear Shop Now\"]")).click();
    }

    @Test
    public void TC_03_() {
        driver.get("https://developer.salesforce.com/docs/component-library/overview/components");

        // Shadow 1
        WebElement hgf360 = driver.findElement(By.xpath("//hgf-c360nav"));
        SearchContext hgf360ShadowRoot = hgf360.getShadowRoot();

        // Shadow 2
        WebElement hgf360Login = hgf360ShadowRoot.findElement(By.cssSelector("hgf-c360login"));
        SearchContext hgf360LoginShadowRoot = hgf360Login.getShadowRoot();

        // Shadow 3
        WebElement hgfButton = hgf360LoginShadowRoot.findElement(By.cssSelector("hgf-popover[class='hgf-popover']>hgf-button"));
        SearchContext hgfButtonShadowRoot = hgfButton.getShadowRoot();

        System.out.println(hgfButtonShadowRoot.findElement(By.cssSelector("button.hgf-button")).getDomAttribute("part"));

    }

    @Test
    public void TC_04_() {
        driver.get("");

    }

    @Test
    public void TC_05_() {
        driver.get("");

    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }
}
