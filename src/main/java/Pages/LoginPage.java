package Pages;

import Base.TestBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends TestBase {


    @FindBy(xpath = "//div[@class='login_logo']") private WebElement loginLogo;
    @FindBy(xpath = "//input[@id='user-name']") private WebElement userName;
    @FindBy(xpath = "//input[@id='password']") private WebElement password;
    @FindBy(xpath = "//input[@id='login-button']") private WebElement button;


    public LoginPage()
    {
        PageFactory.initElements(driver,this);
    }

    public String loginToApplication()
    {
        userName.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        button.click();
        return driver.getCurrentUrl();
    }


    public boolean verifyLoginLogo()
    {
        return loginLogo.isDisplayed();
    }

    public String verifyTitleOfApp()
    {
        return driver.getTitle();
    }


    public  String verifyUrlOfApp()
    {
        return driver.getCurrentUrl();
    }

}
