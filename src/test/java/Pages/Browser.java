package Pages;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser {

    public static WebDriver driver;


        static public void OpenBrowser(String url){
            WebDriver driver=new ChromeDriver();
            driver.get(url);
            Browser.driver=driver;

        }



       static public void CloseBrowser(){
            driver.quit();
        }





}
