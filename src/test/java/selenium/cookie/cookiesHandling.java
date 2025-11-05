package selenium.cookie;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class cookiesHandling {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.tcs.com/");

        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5));

        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By
                .xpath("//button[@id='onetrust-accept-btn-handler']"))));
        driver.findElement(By
                .xpath("//button[@id='onetrust-accept-btn-handler']")).click();


        /*//add cookie
        Cookie ck=new Cookie("Company","saurav.com");
        driver.manage().addCookie(ck);*/


       /* //get cookie by name
        Cookie name= driver.manage().getCookieNamed("Company");
        System.out.println(name);*/

        /*//delete cookie
        driver.manage().deleteCookieNamed("Company");
        */

        //driver.manage().deleteAllCookies();

        //get Cookie
      /* Set<Cookie> allcookies= driver.manage().getCookies();
       for(Cookie c:allcookies){
           System.out.println(c);
       }*/




    }
}
