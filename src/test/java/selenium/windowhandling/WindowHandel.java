package selenium.windowhandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandel {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.findElement(By.id("openwindow")).click();

        String parenWindow= driver.getWindowHandle();

        Set<String> allWindow=driver.getWindowHandles();
        System.out.println(allWindow);
        for(String s:allWindow){
            if(!s.contentEquals(parenWindow)){
                driver.switchTo().window(s);
                driver.findElement(By.linkText("BLOG")).click();
                System.out.println( driver.getTitle());
                driver.close();

            }
        }
        driver.switchTo().window(parenWindow);
        System.out.println( driver.getTitle());
        driver.findElement(By.id("benzcheck")).click();

        driver.quit();


    }
}
