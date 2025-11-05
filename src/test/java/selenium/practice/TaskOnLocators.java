package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TaskOnLocators {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        System.out.println("Before login ");
        driver.findElement(By.name("login-button")).click();
        System.out.println("after login ");
        //handle alert first

        WebElement t= driver.findElement(By.className("inventory_item_name"));
        System.out.println("located className");
        String title=t.getText();
        System.out.println("Title of the page: "+title);
        List<WebElement> c=driver.findElements(By.tagName("div"));
        System.out.println("Numbers of div tag: "+c.size());
        driver.findElements(By.linkText("Twitter"));
        driver.findElements(By.linkText("Faceb"));
        driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        String ctitle=driver.getCurrentUrl();
        System.out.println("URL of the current page: "+ctitle);

        driver.close();

    }

}
