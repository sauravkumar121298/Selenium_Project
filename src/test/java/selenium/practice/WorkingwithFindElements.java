package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class WorkingwithFindElements {
    public static void main(String[] args) {
        WebDriver d=new ChromeDriver();
        d.get("https://www.amazon.in/");
        List<WebElement> totaln= d.findElements(By.tagName("a"));
        System.out.println("total link: " +totaln.size());
        for(int i=0;i<10;i++){
            String text=totaln.get(i).getText();
            System.out.println(text);
        }

         d.close();
    }
}
