import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

/*
проверить, что первый чекбокс unchecked, отметить
первый чекбокс, проверить что он checked. Проверить, что второй чекбокс
checked, сделать uncheck, проверить, что он unchecked
Локатор: By.cssSelector("[type=checkbox]”)
 */

public class CheckboxesTest {

    @Test
    public void checkBoxes() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        try {
            List<WebElement> checkboxes = driver.findElements(By.cssSelector("[type=checkbox]")); //получаем список чекбоксов

            Assert.assertFalse(checkboxes.get(0).isSelected()); //проверяем, что первый чекбокс unchecked
            checkboxes.get(0).click(); //нажимаем на чекбокс
            Assert.assertTrue(checkboxes.get(0).isSelected()); //проверяем, что первый чекбокс checked после нажатия

            Assert.assertTrue(checkboxes.get(1).isSelected());
            checkboxes.get(1).click();
            Assert.assertFalse(checkboxes.get(1).isSelected());
        } finally {
            driver.quit();
        }
    }
}
