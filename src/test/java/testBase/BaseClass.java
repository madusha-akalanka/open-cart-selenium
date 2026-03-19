package testBase;

import baseObject.HomePage;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class BaseClass {

    protected static WebDriver driver;
    public HomePage homePage;
    public Logger logger;
    public Properties prop;

    @BeforeClass(groups = {"sanity", "master", "regression", "datadriven"})
    @Parameters({"os", "browser"})
    public void setup(String os, String br) throws IOException {

        FileReader file = new FileReader("src/test/resources/config.properties");
        prop = new Properties();
        prop.load(file);


        logger = LogManager.getLogger(this.getClass());

        //Local Environment
        if (prop.getProperty("execute_env").equalsIgnoreCase("local")) {


            switch (br.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                default:
                    System.out.println("Invalid Browser Name");
                    return;
            }
        }

        //Remote Environment
        if (prop.getProperty("execute_env").equals("remote")) {

            DesiredCapabilities desiredCapabilities = new DesiredCapabilities();


            if (os.equalsIgnoreCase("windows")) {
                desiredCapabilities.setPlatform(Platform.WIN11);
            } else if (os.equalsIgnoreCase("MAC")) {
                desiredCapabilities.setPlatform(Platform.MAC);
            } else {
                System.out.println("No Matching os");
                return;
            }


            switch (br.toLowerCase()) {
                case "chrome":
                    desiredCapabilities.setBrowserName("chrome");
                    break;
                case "edge":
                    desiredCapabilities.setBrowserName("MicrosoftEdge");
                    break;
                default:
                    System.out.println("No Matching browser");
                    return;
            }
            driver = new RemoteWebDriver(new URL("http://192.168.1.102:4444/wd/hub"), desiredCapabilities);

        }

        homePage = new HomePage(driver);
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println(prop.getProperty("appURL"));
        driver.get(prop.getProperty("appURL"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(homePage.lnkMyAccount));
    }

    @AfterClass(groups = {"sanity", "master", "regression", "datadriven"})
    public void tearDown() {
        driver.quit();
    }


    public String captureScreenShot(String tname) {
        String timestamp = new SimpleDateFormat("yyyy-dd-mm_HH-MM-ss").format(new Date());
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timestamp + ".png";
        File dir = new File(System.getProperty("user.dir") + "/screenshots");
        if (!dir.exists()) {
            dir.mkdir();
        }
        File targetFile = new File(targetFilePath);
        sourceFile.renameTo(targetFile);

//        try {
//            FileUtils.copyFile(sourceFile, targetFile);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
        return targetFilePath;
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
