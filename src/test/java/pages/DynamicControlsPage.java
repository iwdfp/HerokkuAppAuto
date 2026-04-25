package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage extends BasePage {

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "dynamic_controls");
    }
    //нажать кнопку remove
    public void clickRemove() {
        driver.findElement(By.xpath("//button[text()='Remove']")).click();
    }
    //нажать кнопку enable
    public void clickEnable() {
        driver.findElement(By.xpath("//button[text()='Enable']")).click();
    }
    //проверить, что чекбокс исчез
    public void checkCheckbox() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated
                (By.xpath("//input[@type='checkbox']")));
    }
    //дождаться появления надписи
    public void waitItsGone() {
       wait.until(ExpectedConditions.textToBe
               (By.xpath("//p[@id='message']"), "It's gone!"));
    }
    //дождаться появления надписи
    public void waitItsEnabled() {
        wait.until(ExpectedConditions.textToBe
                (By.xpath("//p[@id='message']"), "It's enabled!"));
    }
    //проверить, что инпут disabled
    public void checkInputDisabled() {
        driver.findElement(By.xpath("//input[@type='text' and @disabled]"));
    }
    //проверить, что инпут enabled
    public void checkInputEnabled() {
        driver.findElement(By.xpath("//input[@type='text' and not(@disabled)]"));
    }
}
