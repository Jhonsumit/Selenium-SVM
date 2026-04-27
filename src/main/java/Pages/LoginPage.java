package Pages;

import Base.TestBase;
import Utility.ReadData;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.FileNotFoundException;

public class LoginPage extends TestBase {


    @FindBy(xpath = "//div[@class='login_logo']")
    private WebElement loginLogo;
    @FindBy(xpath = "//input[@id='user-name']")
    private WebElement userName;
    @FindBy(xpath = "//input[@id='password']")
    private WebElement password;
    @FindBy(xpath = "//input[@id='login-button']")
    private WebElement button;


    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    public String loginToApplication() throws FileNotFoundException, InterruptedException {
        userName.sendKeys(ReadData.readPropertyFile("username"));
        Thread.sleep(3000);
        password.sendKeys(ReadData.readPropertyFile("password"));
        Thread.sleep(3000);
        button.click();
        return driver.getCurrentUrl();
    }




    public boolean verifyLoginLogo() {
        return loginLogo.isDisplayed();
    }

    public String verifyTitleOfApp() {
        return driver.getTitle();
    }


    public String verifyUrlOfApp() {
        return driver.getCurrentUrl();
    }

}
