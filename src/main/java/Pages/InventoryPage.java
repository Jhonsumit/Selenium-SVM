package Pages;

import Base.TestBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends TestBase {

    @FindBy(xpath = "//span[@class='title']") private WebElement prodctLable;
    @FindBy(xpath = "//select[@class='product_sort_container']") private WebElement productSorter;
    @FindBy(xpath = "//li[@class='social_twitter']//a") private WebElement socialTwitterLogo;
    @FindBy(xpath = "//li[@class='social_facebook']//a") private WebElement socialFacebookLogo;
    @FindBy(xpath = "//li[@class='social_linkedin']//a") private WebElement socialLinkdinLogo;
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']") private WebElement backPackProduct;
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-bike-light']") private WebElement bikeLightproduct;
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']") private WebElement boltTshirtProduct;
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-fleece-jacket']") private WebElement fleeceJacketProduct;
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-onesie']") private WebElement onesieProduct;
    @FindBy(xpath = "//button[@id='add-to-cart-test.allthethings()-t-shirt-(red)']") private WebElement redTshirtProduct;
    @FindBy(xpath = "//div[@id='shopping_cart_container']") private WebElement cartButton;

    public InventoryPage()
    {
        PageFactory.initElements(driver,this);
    }

    public String verifyLabel()
    {
        return prodctLable.getText();
    }

    public boolean verifyFacebookLogo()
  {
      return socialFacebookLogo.isDisplayed();
  }
    public boolean verifyLinkedINLogo()
    {
        return socialLinkdinLogo.isDisplayed();
    }
    public boolean verifysocialTwitterLogo()
    {
        return socialTwitterLogo.isDisplayed();
    }

    public String add6Product() throws InterruptedException {
        Select s = new Select(productSorter);
        s.selectByVisibleText("Price (low to high)");
        backPackProduct.click();
        Thread.sleep(3000);
        bikeLightproduct.click();
        Thread.sleep(3000);
        boltTshirtProduct.click();
        Thread.sleep(3000);
        fleeceJacketProduct.click();
        Thread.sleep(3000);
        onesieProduct.click();
        Thread.sleep(3000);
        redTshirtProduct.click();
        return cartButton.getText();
    }






}
