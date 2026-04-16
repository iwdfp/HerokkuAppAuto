import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

/*
Проверить соответствие параграфа орфографии
Локатор: By.tagName(“p”)
 */

public class TyposTest {

    @Test
    public void checkParagraph() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/typos");

        try {
            String text = driver.findElement(By.xpath("(//p)[2]")).getText();
            Assert.assertEquals(text, "Sometimes you'll see a typo, other times you won't.");
        } finally {
            driver.quit();
        }
    }
}
