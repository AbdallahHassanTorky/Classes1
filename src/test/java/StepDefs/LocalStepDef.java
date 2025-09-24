//package StepDefs;
//
//import Pages.Browser;
//import Pages.LoginPage;
//import Pages.ProductsPage;
//import Pages.CartPage;
//import io.cucumber.java.en.*;
//import static org.testng.Assert.assertEquals;
//import io.qameta.allure.Step;
//import org.testng.asserts.SoftAssert;
//
//public class LocalStepDef {
//
//     LoginPage loginPage;
//     ProductsPage productsPage;
//    SoftAssert softAssert=new SoftAssert();
//
//    @Given("user is on login page")
//    public void user_is_on_login_page() {
//        loginPage = new LoginPage();
//        System.out.println("Step passed: User is on login page");
//    }
//
//    @When("user logs in with username {string} and password {string}")
//    public void user_logs_in(String user, String pass) {
//        loginPage.UserName(user);
//        loginPage.Password(pass);
//        loginPage.LoginButton();
//        System.out.println("Step passed: User logged in");
//    }
//
//    @Then("user should be redirected to the products page")
//    public void user_should_be_redirected_to_products_page() {
//        String actualUrl = Browser.driver.getCurrentUrl();
//        String expectedUrl = "https://www.saucedemo.com/inventory.htm";
//
//        softAssert.assertEquals(actualUrl, expectedUrl, "Step failed: Not redirected to Products page");
//        System.out.println("Checked products page");
//
//    }
//
//    @And("user adds product to cart")
//    public void user_adds_product_to_cart() {
//        productsPage = new ProductsPage();
//        productsPage.AddToCart();
//        System.out.println("Step passed: Product added to cart");
//    }
//
//    @And("user goes to cart")
//    public void user_goes_to_cart() throws InterruptedException {
//        Thread.sleep(1000);
//        productsPage.ClickOnCart();
//        String actualUrl = Browser.driver.getCurrentUrl();
//        String expectedUrl = "https://www.saucedemo.com/cart.html"; // صححت URL
//        softAssert.assertEquals(actualUrl, expectedUrl, "Step failed: User did not reach Cart page");
//        System.out.println("Checked cart page");
//softAssert.assertAll();
//
//    }
//
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
package StepDefs;

import Pages.Browser;
import Pages.LoginPage;
//import Pages.ProductsPage;
import Pages.CartPage;
import io.cucumber.java.en.*;
import org.testng.asserts.SoftAssert;

public class LocalStepDef {

    private LoginPage loginPage;
//    private ProductsPage productsPage;
    private CartPage cartPage;
    private final SoftAssert softAssert = new SoftAssert();

    @Given("user is on login page")
    public void user_is_on_login_page() {
        loginPage = new LoginPage(Browser.driver);
        loginPage.openPage(); // ✅ Abstraction من PageActions
        System.out.println("Step passed: User is on login page");
    }

    @When("user logs in with username {string} and password {string}")
    public void user_logs_in(String user, String pass) {
        loginPage.enterUserName(user);
        loginPage.enterPassword(pass);
        loginPage.clickLogin();
        System.out.println("Step passed: User logged in");
    }

    @Then("user should be redirected to the products page")
    public void user_should_be_redirected_to_products_page() {
        String actualUrl = Browser.driver.getCurrentUrl();
        String expectedUrl = "https://www.saucedemo.com/inventory.html"; // ✅ صح

        softAssert.assertEquals(actualUrl, expectedUrl,
                "Step failed: Not redirected to Products page");
        System.out.println("Checked products page");
    }
//
//    @And("user adds product to cart")
//    public void user_adds_product_to_cart() {
//        productsPage = new ProductsPage(Browser.driver);
//        productsPage.addToCart();
//        System.out.println("Step passed: Product added to cart");
//    }
//
//    @And("user goes to cart")
//    public void user_goes_to_cart() throws InterruptedException {
//        Thread.sleep(1000); // 👈 ممكن نستبدلها ExplicitWait بعدين
//        productsPage.clickOnCart();
//
//        String actualUrl = Browser.driver.getCurrentUrl();
//        String expectedUrl = "https://www.saucedemo.com/cart.html";
//        softAssert.assertEquals(actualUrl, expectedUrl,
//                "Step failed: User did not reach Cart page");
//        System.out.println("Checked cart page");
//
//        softAssert.assertAll();
//    }

    @And("user clicks on checkout")
    public void user_clicks_on_checkout() {
        cartPage = new CartPage(Browser.driver);
        cartPage.clickCheckout(); // ✅ الميثود من CartPage
        System.out.println("Step passed: User clicked checkout");
    }
}
