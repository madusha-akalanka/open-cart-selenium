package testCases;

import baseObject.LoginPage;
import baseObject.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass {

    LoginPage loginPage;
    MyAccountPage myAccountPage;

    @Test(groups = {"sanity", "regression"})
    public void verifyLoginWithValidCredentials() {
        try {
            logger.info("*****TC_002_LoginTest start****");
            logger.debug("Capturing application debug");
            homePage.myAccountNavigation();
            logger.info("Click Login ");
            homePage.clickLoginButton();

            loginPage = new LoginPage(getDriver());
            loginPage.getEmailAddress().sendKeys(prop.getProperty("email"));
            loginPage.getPassword().sendKeys(prop.getProperty("password"));
            loginPage.clickLogin();
            myAccountPage = new MyAccountPage(getDriver());
            boolean targetPage = myAccountPage.isMyPageExists();
            Assert.assertTrue(targetPage);
        } catch (Exception e) {

            logger.error("Test Failed");
            logger.debug("debug Logs");
            Assert.fail();
        }


        logger.info("*****TC_002_LoginTest Finished****");

    }
}
