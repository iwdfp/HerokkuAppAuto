package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContextMenuPage extends BasePage {

    public ContextMenuPage(WebDriver driver) {
        super(driver);
    }

    //открытие страницы
    public void open() {
        driver.get(BASE_URL + "context_menu");
    }
    //нажимаем правой кнопкой на элемент
    public void contexMenu() {
        actions
                .moveToElement(driver.findElement(By.id("hot-spot")))
                .contextClick()
                .perform();
    }
    //преключаемся на алерт, читаем текст и принимаем
    public String alertAccept() {
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        return alertText;
    }
}
