package tests.registration;

import support.TestData;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegisterPage;
import java.time.Duration;

public class RegisterTestCases {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        ChromeOptions ops = new ChromeOptions();
        driver = new ChromeDriver(ops);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://practice.expandtesting.com/register");
    }

    @Test
    public void register(){
        RegisterPage registerPage = new RegisterPage(driver);
        String password = TestData.password();
        registerPage.insertusername(TestData.username(), password, password);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        registerPage.registerationBtn();
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000); //to see the result before close
        driver.quit();
    }

}