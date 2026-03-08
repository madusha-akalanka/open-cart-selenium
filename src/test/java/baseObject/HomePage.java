package baseObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {


    @FindBy(xpath = "//span[normalize-space()=\"My Account\"]")
   public WebElement lnkMyAccount;

    @FindBy(xpath = "//a[normalize-space()=\"Register\"]")
    WebElement lnkRegister;

    @FindBy(xpath = "//a[normalize-space()=\"Login\"]")
    WebElement lnkLogin;

    public HomePage(WebDriver driver) {
        super(driver);
    }


    public void myAccountNavigation() {
        lnkMyAccount.click();
    }

    public void clickRegisterButton() {
        lnkRegister.click();
    }

    public void clickLoginButton() {
        lnkLogin.click();
    }

}
