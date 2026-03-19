package testCases;

import baseObject.LoginPage;
import baseObject.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_003_LoginDDT extends BaseClass {

    LoginPage loginPage;
    MyAccountPage myAccountPage;

    @Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class,groups = {"datadriven"})
    public void verifyLoginDDT(String email, String password, String exp) {

        try {
            logger.info("*****TC_003_LoginDDT start****");
            logger.debug("Capturing application debug");
            homePage.myAccountNavigation();
            logger.info("Click Login ");
            homePage.clickLoginButton();

            loginPage = new LoginPage(getDriver());
            logger.info("send userName");
            loginPage.getEmailAddress().sendKeys(email);
            logger.info("send Password");
            loginPage.getPassword().sendKeys(password);
            loginPage.clickLogin();
            myAccountPage = new MyAccountPage(getDriver());
            boolean targetPage = myAccountPage.isMyPageExists();

            if (exp.equalsIgnoreCase("Valid")) {
                if (targetPage == true) {
                    myAccountPage.clickLogOut();
                    Assert.assertTrue(true);
                } else {
                    Assert.assertTrue(false);
                }
            }

            if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage == true) {
                    myAccountPage.clickLogOut();
                    Assert.assertTrue(false);
                } else {
                    Assert.assertTrue(true);
                }
            }
        } catch (Exception e) {
            Assert.fail();
        }
        logger.info("*****TC_003_LoginDDT End****");

    }

}
