package selenium.Seleniumbasic;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumExample {
    public static void main(String[] args)  {
        ChromeOptions cp= new ChromeOptions();
        cp.setBinary("D:\\chrome-win64\\chrome-win64\\chrome.exe");
        WebDriver driver= new ChromeDriver(cp);
       // WebDriver driver =new EdgeDriver();
        //WebDriver driver=new InternetExplorerDriver();
        driver.get("https://expired.badssl.com/ a");
        System.out.println("the title is: "+driver.getTitle());
        driver.close();


    }
}
