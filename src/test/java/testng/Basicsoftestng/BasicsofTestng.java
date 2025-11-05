package testng.Basicsoftestng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class BasicsofTestng {;
    WebDriver driver;
    @BeforeMethod
    public void setUp(){
         driver=new ChromeDriver();
    }
    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(4000);
        driver.close();

    }

    @Test(priority = 2)
    public void test(){

        driver.get("https://edso.in/");
    }
    @Test(priority =1)
    public void test1(){

        driver.get("https://mvnrepository.com/");
    }
}
