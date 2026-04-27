package TestCases;

import Base.TestBase;
import Pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;

public class LoginPageTest extends TestBase {

    LoginPage login;

    @BeforeMethod
    public void setup() throws Exception {
        initialization();
        login = new LoginPage();

    }

    @Test

    public void verifyUrlTest() {
        String expUrl = "https://www.saucedemo.com/";
        String actUrl = login.verifyUrlOfApp();

        Assert.assertEquals(actUrl, expUrl);
    }

    @Test
    public void verifyLoginTest() throws FileNotFoundException, InterruptedException {
        String expURL = "https://www.saucedemo.com/inventory.html";
        String actURl = login.loginToApplication();
        Assert.assertEquals(actURl, expURL);
    }

    @Test
    public void verifyLoginLogoTest() {
        boolean result = login.verifyLoginLogo();
        Assert.assertEquals(result, true);
    }

    @Test
    public void verifyTitleTest() {

        String expTitle = "Swag Labs";
        String actTitle = login.verifyTitleOfApp();
        Assert.assertEquals(actTitle, expTitle);
    }

    @AfterMethod
    public void closeBrowser() {
        driver.close();
    }
}
