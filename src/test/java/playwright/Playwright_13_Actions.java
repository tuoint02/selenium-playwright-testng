package playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.BoundingBox;
import com.microsoft.playwright.options.KeyboardModifier;
import com.microsoft.playwright.options.MouseButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Playwright_13_Actions {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(1000));
        page = browser.newPage();
    }

    @Test
    public void TC_01_Hover() {
        page.navigate("https://automationfc.github.io/jquery-tooltip/");
        page.locator("input#age").hover();
        assertThat(page.locator("div.ui-tooltip-content")).hasText("We ask for your age only for statistical purposes.");
    }

    @Test
    public void TC_02_Hover() {
        page.navigate("https://www.telerik.com/support/demos");
        page.locator("button.TK-Products-Menu-Item-Button").hover();
        page.locator("//a[text()='Test Studio']").click();
        Assert.assertTrue(page.locator("//h2[text()='Automated Testing That Just Works']").isVisible());
    }

    @Test
    public void TC_03_ClickAndHold() {
        page.navigate("https://automationfc.github.io/jquery-selectable/");

        // Chọn từ 9 đến 20
        List<Locator> numbers = page.locator("ol#selectable>li.ui-state-default").all();
        numbers.get(8).hover();
        page.mouse().down();
        numbers.get(19).hover();
        page.mouse().up();

        Assert.assertEquals(page.locator("ol#selectable>li.ui-selected").all().size(),12);
    }

    @Test
    public void TC_04_ClickAndHold() {
        // Chọn nhiều block ngẫu nhiên
        // Nhấn Ctrl xuống
        // Chọn các số
        // Nhả Ctrl ra
        page.navigate("https://automationfc.github.io/jquery-selectable/");
        List<Locator> numbers = page.locator("ol#selectable>li.ui-state-default").all();

        //Cách 1: Dùng vòng lặp
        Locator.ClickOptions ctrlClick = new Locator.ClickOptions().setModifiers(List.of(KeyboardModifier.CONTROLORMETA));
        // Cách 1-1 truyền trực tiếp mảng trong vòng lặp
        for (int index : new int[]{8,10,12,15,19}) {
            numbers.get(index).click(ctrlClick);
        }

        // Cách 1-2 khởi tạo biến dùng trong vòng lặp
//        int[] numberInt = new int[]{8,10,12,15,19};
//        for (int i: numberInt) {
//            numbers.get(i).click(ctrlClick);
//        }

//        Cách 2: Dùng vòng lặp cách khác
//        Locator.ClickOptions ctrlClick = new Locator.ClickOptions().setModifiers(List.of(KeyboardModifier.CONTROLORMETA));
//
//        List<Integer> numberSelect = new ArrayList<>();
//        numberSelect.add(8);
//        numberSelect.add(10);
//        numberSelect.add(12);
//        numberSelect.add(15);
//        numberSelect.add(19);
//        for (int i: numberSelect) {
//            numbers.get(i).click(ctrlClick);
//        }

        // Cách 3: Nhấn từng số cần chọn
//        Locator.ClickOptions ctrlClick = new Locator.ClickOptions().setModifiers(List.of(KeyboardModifier.CONTROLORMETA));
//        numbers.get(8).click(ctrlClick);
//        numbers.get(10).click(ctrlClick);
//        numbers.get(12).click(ctrlClick);
//        numbers.get(15).click(ctrlClick);
//        numbers.get(19).click(ctrlClick);

        Assert.assertEquals(page.locator("ol#selectable>li.ui-selected").all().size(),5);
    }

    @Test
    public void TC_05_Double_Click() {
        page.navigate("https://automationfc.github.io/basic-form/index.html");

        page.locator("//button[text()='Double click me']").dblclick();
        assertThat(page.locator("p#demo")).hasText("Hello Automation Guys!");
    }

    @Test
    public void TC_06_Right_Click() {
        page.navigate("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        Locator quitMenu = page.locator("li.context-menu-icon-quit");

        // Hidden
        assertThat(quitMenu).isHidden();

        // Right click
        page.locator("//span[text()='right click me']").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));

        // Visible
        assertThat(quitMenu).isVisible();

        // Hover vào button Quit
        quitMenu.hover();

        // Visible + hover
        assertThat(page.locator("li.context-menu-icon-quit.context-menu-visible.context-menu-hover")).isVisible();

        // Viết code xử lý Alert trước rồi mới click sau
        page.onDialog(dialog -> {
            dialog.accept();
        });

        // Click vào Quit
        quitMenu.click();

        // Hidden
        assertThat(quitMenu).isHidden();
    }

    @Test
    public void TC_07_Drag_Drop_HTML4() {
        page.navigate("https://automationfc.github.io/kendo-drag-drop/");

        Locator sourceCircle = page.locator("div#draggable");
        Locator targetCircle = page.locator("div#droptarget");
        sourceCircle.dragTo(targetCircle);
        assertThat(targetCircle).hasText("You did great!");
    }

    @Test
    public void TC_08_Drag_Drop_HTML5() {
        page.navigate("https://automationfc.github.io/drag-drop-html5/");
        Locator source = page.locator("div#column-a");
        Locator target = page.locator("div#column-b");
        source.dragTo(target);
        assertThat(page.locator("div#column-b>header")).hasText("A");
        assertThat(page.locator("div#column-a>header")).hasText("B");
    }

    @Test
    public void TC_09_Drag_Drop_HTML5_Position() {
        page.navigate("https://automationfc.github.io/drag-drop-html5/");
        Locator source = page.locator("div#column-a");
        Locator target = page.locator("div#column-b");

        dragAndDropByMouse(source, target);

        assertThat(page.locator("div#column-b>header")).hasText("A");
        assertThat(page.locator("div#column-a>header")).hasText("B");
    }

    public  void dragAndDropByMouse(Locator source, Locator target){
        source.scrollIntoViewIfNeeded();
        BoundingBox sourceBox = source.boundingBox();
        BoundingBox targetBox = target.boundingBox();

        double sourceX = sourceBox.x + sourceBox.width/2;
        double sourceY = sourceBox.y + sourceBox.height/2;
        double targetX = targetBox.x + targetBox.width/2;
        double targetY = targetBox.y + targetBox.height/2;

        page.mouse().move(sourceX,sourceY);
        page.mouse().down();

        page.mouse().move(targetX,targetY,new Mouse.MoveOptions().setSteps(10));
        page.mouse().up();
    }

    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}
