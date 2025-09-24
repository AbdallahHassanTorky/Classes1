package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// ✅ Inheritance: كل Page هتورث من BasePage
public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    // ✅ Encapsulation: Methods عامة للتعامل مع العناصر
    protected void enterText(By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void clickElement(By locator) {
        WebElement element = driver.findElement(locator);
        element.click();
    }
}
