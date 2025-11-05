package selenium.iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class frames {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demoqa.com/frames");
       /*List<WebElement> frames= driver.findElements(By.tagName("iframe"));
        System.out.println(frames.size());*/
        //by name or ID
       // driver.switchTo().frame("frame2");

        //by WebElement
        //WebElement frame= driver.findElement(By.xpath("//iframe[@id='frame1']"));
        WebElement frame1= driver.findElement(By.id("frame1"));
        driver.switchTo().frame(frame1);
        WebElement element=driver.findElement(By.id("sampleHeading"));
        System.out.println(element.getText());
        driver.switchTo().parentFrame();
        WebElement pframe= driver.findElement(By.xpath("//h1[text()='Frames']"));
        System.out.println(pframe.getText());


    }
}
