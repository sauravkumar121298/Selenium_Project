package selenium.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        WebElement src= driver.findElement(By.xpath("//span[text()='Login']"));


        Actions a=new Actions(driver);
        a.moveToElement(src).pause(2000).perform();
        driver.close();
    }
}
