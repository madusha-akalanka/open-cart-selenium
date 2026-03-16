package testCases;


import baseObject.RegisterPage;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;


public class TC_001_AccountRegistration extends BaseClass {


    RegisterPage registerPage;


    @Test(groups = {"master"})
    void verifyAccountRegistration() {

        try {

            logger.info("*******Starting TC_001_AccountRegistration Test *******");
            homePage.myAccountNavigation();
            logger.info("Click on the My Account Navigation");
            homePage.clickRegisterButton();
            logger.info("Click on the Register from Drop drown");
            registerPage = new RegisterPage(driver);
            logger.info("Providing User Details");
            registerPage.setFirstName(randomString().toUpperCase());
            registerPage.getLastName().sendKeys(randomString().toUpperCase());
            registerPage.getEmail().sendKeys(alphaNumeric());
            registerPage.getTelePhone().sendKeys(randomNumber());


            String password = randomString() + randomNumber();
            registerPage.getPassword().sendKeys(password);
            registerPage.getReTypePassword().sendKeys(password);

            logger.info("Click on the Privacy Policy Check Box");
            registerPage.clickPrivacyPolicyCheckBox();
            logger.info("Click on the Confirm Button");
            registerPage.confirmButtonClick();

            logger.info("Validating the Expected Message");
            String confirmMessage = registerPage.getConfirmMessage().getText();
            Assert.assertEquals(confirmMessage, "Your Account Has Been Created!");

        }catch (Exception e){
            logger.error("Test Failed");
            logger.debug("debug Logs");
            Assert.fail();
        }
        logger.info("*******Ending TC_001_AccountRegistration Test *******");


    }

    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);

    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String alphaNumeric() {
        String number = RandomStringUtils.randomNumeric(3);
        String alphabetics = RandomStringUtils.randomAlphabetic(4);
        return (alphabetics + number + "@yopmail.com");
    }
}
