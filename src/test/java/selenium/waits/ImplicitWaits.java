package selenium.waits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ImplicitWaits {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
        driver.findElement(By.id("btn1")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));

        WebElement textBox=driver.findElement(By.id("txt1"));
        System.out.println(textBox.isDisplayed());
        textBox.sendKeys("Saurav");


    }
}
