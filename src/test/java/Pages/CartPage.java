//package Pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//
//public class CartPage {
//    private WebDriver Driver= Browser.driver;
//
//
//  private   WebElement Checkout= Driver.findElement(By.xpath(
//          "//button[@data-test=\"checkout\"]"  ));
//
//
//  public void CheckoutButton(){
//      Checkout.click();
//
//  }
//
//
//
//}
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage implements PageActions {

    // ✅ Encapsulation: locators private
    private By checkoutButton = By.xpath("//button[@data-test='checkout']");

    // ✅ Inheritance: WebDriver جاي من BasePage
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ✅ Encapsulation: Method عامة للتعامل مع العنصر
    public void clickCheckout() {
        clickElement(checkoutButton);  // من BasePage
    }

    // ✅ Abstraction: لازم نطبق PageActions
    @Override
    public void openPage() {
        driver.get("https://www.saucedemo.com/cart.html");
    }

    @Override
    public boolean validatePage() {
        return driver.getCurrentUrl().contains("cart");
    }
}
