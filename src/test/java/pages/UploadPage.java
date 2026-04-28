package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;

public class UploadPage extends BasePage {

    public UploadPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "upload");
    }
    //загружаем файл, передавая его имя
    public void loadFile(String fileName) {
        File file = new File("src/test/resources/" + fileName);
        driver.findElement(By.cssSelector("[type=file]"))
                .sendKeys(file.getAbsolutePath());
        driver.findElement(By.cssSelector("[type=submit]")).click();
    }
    //проверяем, загружен ли файл
    public String checkUpload() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.cssSelector("[class='panel text-center']"))).getText();
    }
}
