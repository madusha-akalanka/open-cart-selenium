package baseObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomPage {


    @FindBy(xpath = "//span[normalize-space()=\"My Account\"]")
    WebElement lnkMyAccount;

    @FindBy(xpath = "//a[normalize-space()=\"Register\"]")
    WebElement lnkRegister;

    @FindBy(xpath = "//a[normalize-space()=\"Login\"]")
    WebElement lnkLogin;


    void myAccountNavigation() {
        lnkMyAccount.click();
    }

    void clickRegisterButton() {
        lnkRegister.click();
    }

    void clickLoginButton() {
        lnkLogin.click();
    }

}
