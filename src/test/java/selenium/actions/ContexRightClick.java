package selenium.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContexRightClick {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        WebElement elementRight= driver.findElement(By
                .xpath("//span[@class='context-menu-one btn btn-neutral']"));

        Actions r=new Actions(driver);
        r.contextClick(elementRight)
                .perform();

    }
}
