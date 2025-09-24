//package Pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//
//public class LoginPage {
//
//    WebDriver Driver= Browser.driver;
//
//   private WebElement UserName = Driver.findElement(By.xpath("//input[@placeholder=\"Username\"]"));
//    private WebElement Password = Driver.findElement(By.xpath("//input[@placeholder=\"Password\"]"));
//    private WebElement LoginButton = Driver.findElement(By.xpath("//input[@class=\"submit-button btn_action\"]"));
//
//public void UserName(String user){
//    UserName.sendKeys(user);
//}
//public void Password(String pass){
//    Password.sendKeys(pass);
//}
//public void LoginButton(){
//    LoginButton.click();
//}
//
//
//}
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// ✅ Abstraction: LoginPage بيطبق Interface فيه Actions أساسية
public class LoginPage extends BasePage implements PageActions {

    // ✅ Encapsulation: خليت الـ locators private
    private By userNameField = By.xpath("//input[@placeholder='Username']");
    private By passwordField = By.xpath("//input[@placeholder='Password']");
    private By loginButton = By.xpath("//input[@class='submit-button btn_action']");

    // ✅ Inheritance: LoginPage ورثت الـ driver والـ methods من BasePage
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ✅ Encapsulation: بدل ما أخلي الـ WebElement public بعمل method تتعامل معاه
    public void enterUserName(String user) {
        enterText(userNameField, user);  // من BasePage
    }

    // ✅ Polymorphism (Overloading): ممكن أكتب method تانية تدخل يوزر نيم + مسافة إضافية لو عايز أختبر input غلط
    public void enterUserName(String user, boolean withSpace) {
        if (withSpace) {
            enterText(userNameField, user + " ");
        } else {
            enterText(userNameField, user);
        }
    }


    public void enterPassword(String pass) {
        enterText(passwordField, pass);

    }

    public void clickLogin() {
        clickElement(loginButton);
    }

    // ✅ Abstraction (Implementation من Interface PageActions)
    @Override
    public void openPage() {
        driver.get("https://www.saucedemo.com/");
    }

    @Override
    public boolean validatePage() {
        return driver.getCurrentUrl().contains("saucedemo");
    }



}
