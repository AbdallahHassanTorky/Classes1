package StepDefs;

import Pages.Browser;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        Browser.OpenBrowser("https://www.saucedemo.com/");
    }

    @After
    public void tearDown() {


        Browser.CloseBrowser();
    }
}