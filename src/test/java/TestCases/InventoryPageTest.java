package TestCases;

import Base.TestBase;
import Pages.InventoryPage;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryPageTest extends TestBase {

    LoginPage login;
    InventoryPage invent;

    @BeforeMethod
    public void setup() throws Exception {
        initialization();
        login = new LoginPage();
        invent = new InventoryPage();
        login.loginToApplication();

    }

    @Test
    public void verifyLabelTest() {
        String expLable = "Products";
        String actLable = invent.verifyLabel();
        Assert.assertEquals(actLable, expLable);
        Reporter.log("Label title:-" + actLable);
    }


    @Test
    public void add6ProductTest() throws InterruptedException {
        String expCount = "6";
        String actCount = invent.add6Product();
        Assert.assertEquals(actCount, expCount);
        Reporter.log("Total Product added:-" + actCount);
    }

    @Test
        public  void socialTwitterLogoTest()
    {
        boolean result = invent.verifysocialTwitterLogo();
        Assert.assertTrue(result);
    }
    @AfterMethod
    public void closeBrowser() {
        driver.close();
    }

}
