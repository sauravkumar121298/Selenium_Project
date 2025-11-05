package selenium.alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleAlert {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.findElement(By.id("alertbtn")).click();
       Alert a= driver.switchTo().alert();
       System.out.println( a.getText());
       a.accept();

       driver.findElement(By.id("benzcheck"));

    }
}
