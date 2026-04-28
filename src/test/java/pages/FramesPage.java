package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramesPage extends BasePage {

    public FramesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "iframe");
    }

    public void switchToFrame() {
        driver.switchTo().frame("mce_0_ifr");
    }

    public String getFrameText() {
        return driver.findElement(By.xpath("//body")).getText();
    }
}
