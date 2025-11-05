package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingFindElement {
    public static void main(String[] args) throws InterruptedException {
        WebDriver d=new ChromeDriver();
        d.get("https://www.wikipedia.org/");
       WebElement sinput= d.findElement(By.id("searchInput"));
       sinput.sendKeys("Selenium Automation");
       WebElement c=d.findElement(By.cssSelector("button[type='submit']"));
       c.click();
       //Thread.sleep(5000);
        System.out.println( d.getTitle()); // fetching the previous page title
       d.close();

    }
}
