import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.time.Duration;

/*
добавить 2 элемента, удалить элемент,
проверить количество элементов DELETE
Локаторы xpath:
a. By.xpath("//button[text()='Add Element']")
b. By.xpath("//button[text()='Delete']")
 */

public class AddRemoveElementTest {

    @Test
    public void checkAddRemoveElement() {
        //задаем опции для драйвера
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        //определяем браузер в котором будем работать
        WebDriver driver = new ChromeDriver(options);
        SoftAssert softAssert = new SoftAssert();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/add_remove_elements/"); //открываем страницу по URL

        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();

        try {
            int size = driver.findElements(By.xpath("//button[text()='Delete']")).size();
            softAssert.assertEquals(size, 2);

            driver.findElement(By.xpath("//button[text()='Delete']")).click();

            int size1 = driver.findElements(By.xpath("//button[text()='Delete']")).size();
            softAssert.assertEquals(size1, 1);
        } finally {
            softAssert.assertAll();
            driver.quit(); //закрываем браузер
        }
    }
}
