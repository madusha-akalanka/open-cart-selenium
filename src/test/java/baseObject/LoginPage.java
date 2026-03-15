package baseObject;

import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Getter
public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id=\"input-email\"]")
    WebElement emailAddress;

    @FindBy(id = "input-password")
    WebElement password;

    @FindBy(xpath = "//input[@value=\"Login\"]")
    WebElement btnLogin;

    public void clickLogin(){
        btnLogin.click();
    }
}
