package testCases;

import baseObject.BasePage;
import baseObject.HomePage;
import baseObject.RegisterPage;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import testBase.BaseClass;

import java.time.Duration;

public class TC_001_AccountRegistration extends BaseClass {


    RegisterPage registerPage;


    @Test
    void verifyAccountRegistration() {
        registerPage = new RegisterPage(driver);
        homePage.myAccountNavigation();
        homePage.clickRegisterButton();

        registerPage.setFirstName(randomString().toUpperCase());
        registerPage.getLastName().sendKeys(randomString().toUpperCase());
        registerPage.getEmail().sendKeys(alphaNumeric());
        registerPage.getTelePhone().sendKeys(randomNumber());

        String password = randomString() + randomNumber();
        registerPage.getPassword().sendKeys(password);
        registerPage.getReTypePassword().sendKeys(password);
        registerPage.clickPrivacyPolicyCheckBox();
        registerPage.confirmButtonClick();

        String confirmMessage = registerPage.getConfirmMessage().getText();
        Assert.assertEquals(confirmMessage, "Your Account Has Been Created!");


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
