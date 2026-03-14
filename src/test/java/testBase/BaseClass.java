package testBase;

import baseObject.HomePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.time.Duration;

public class BaseClass {

    protected static WebDriver driver;
    public static HomePage homePage ;
    public Logger logger;

    @BeforeClass
    public void setup() {
        logger= LogManager.getLogger(this.getClass());
        driver = new ChromeDriver();
        homePage= new HomePage(driver);
        System.out.println("BaseClass");
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(homePage.lnkMyAccount));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }


}
