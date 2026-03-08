package baseObject;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Getter
public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(id = "input-firstname")
     WebElement firstName;

    @FindBy(id = "input-lastname")
     WebElement lastName;

    @FindBy(id = "input-email")
    WebElement email;

    @FindBy(id = "input-telephone")
    WebElement telePhone;

    @FindBy(id = "input-password")
    WebElement password;

    @FindBy(id = "input-confirm")
    WebElement reTypePassword;

    @FindBy(xpath = "//input[@name=\"agree\"]")
    WebElement privacyPolicyCheckBox;

    @FindBy(xpath = "//input[@value=\"Continue\"]")
    WebElement btnContinue;

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement confirmMessage;

    public void setFirstName(String firstName) {
        this.firstName.sendKeys(firstName);
    }

    public void confirmButtonClick(){
        btnContinue.click();
    }
    public void clickPrivacyPolicyCheckBox(){
        privacyPolicyCheckBox.click();
    }
}
