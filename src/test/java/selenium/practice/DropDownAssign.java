package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownAssign {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        driver.manage().window().maximize();
        WebElement dd=driver.findElement(By.name("my-select"));
        Select s=new Select(dd);
        s.selectByIndex(3);
        WebElement f= s.getFirstSelectedOption();
        System.out.println(f.getText());
        Thread.sleep(3000);
        s.selectByValue("1");
        WebElement f1= s.getFirstSelectedOption();
        System.out.println(f1.getText());
        Thread.sleep(3000);
        s.selectByVisibleText("Two");
        WebElement f2= s.getFirstSelectedOption();
        System.out.println(f2.getText());

        driver.close();




    }
}
