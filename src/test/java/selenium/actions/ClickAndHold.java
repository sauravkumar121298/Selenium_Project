package selenium.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");

       WebElement elementB= driver.findElement(By.xpath("//li[@name='B']"));

        Actions a=new Actions(driver);
        a.clickAndHold(elementB)
                .pause(5000)
                .release(elementB)
                .build()
                .perform();



    }
}
