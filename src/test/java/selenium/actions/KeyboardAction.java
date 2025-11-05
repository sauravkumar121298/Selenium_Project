package selenium.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardAction {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        WebElement search= driver.findElement(By.name("q"));

        Actions a=new Actions(driver);
        a.moveToElement(search)
                .pause(2000)
                .click(search)
                .pause(3000)
                .keyDown(Keys.SHIFT)
                .sendKeys("t shirt")
                .pause(3000)
                .keyUp(Keys.SHIFT)
                .sendKeys(Keys.ENTER)
                .perform();


    }
}
