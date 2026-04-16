import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

/*
Проверить на возможность ввести различные цифровые и
нецифровые значения, используя Keys.ARROW_UP И
Keys.ARROW_DOWN
 */

public class InputsTest {

    @Test
    public void inputs() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/inputs");

        try {
            WebElement input = driver.findElement(By.tagName("input"));
            input.click();

            int num = 2026;
            input.sendKeys(String.valueOf(num)); //преобразуем int в String
            Assert.assertEquals(input.getAttribute("value"), String.valueOf(num)); //преобразуем int в String
            input.clear();

            String specSymbols = "!№;%:?*()/|";
            input.sendKeys(specSymbols);
            Assert.assertEquals(input.getAttribute("value"), "");
            input.clear();

            String symbols = "hello world";
            input.sendKeys(symbols);
            Assert.assertEquals(input.getAttribute("value"), "");
            input.clear();

            input.sendKeys("5");
            input.sendKeys(Keys.ARROW_UP);
            Assert.assertEquals(input.getAttribute("value"), "6");
            input.sendKeys(Keys.ARROW_UP);
            input.sendKeys(Keys.ARROW_UP);
            Assert.assertEquals(input.getAttribute("value"), "8");
            input.sendKeys(Keys.ARROW_DOWN);
            Assert.assertEquals(input.getAttribute("value"), "7");
            input.sendKeys(Keys.ARROW_DOWN);
            input.sendKeys(Keys.ARROW_DOWN);
            input.sendKeys(Keys.ARROW_DOWN);
            Assert.assertEquals(input.getAttribute("value"), "4");

        } finally {
            driver.quit();
        }
    }
}
