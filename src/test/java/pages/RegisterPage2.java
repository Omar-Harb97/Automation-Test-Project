package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import base.BasePage;
import java.time.Duration;

public class RegisterPage2 extends BasePage {

    SoftAssert softAssert = new SoftAssert();
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By confirmationField = By.name("confirmPassword");
    By registerBtn = By.cssSelector("button[type='submit']");
    public RegisterPage2(WebDriver driver) {super(driver);}

    public void insertusername(String username,
                               String password,
                               String confirmationField) {

        type(this.usernameField, username);
        type(this.passwordField, password);
        type(this.confirmationField, confirmationField);
    }

    public void registerationBtn() {
        scrollAndClick(registerBtn);
    }

    public void CheckReg() {
        String actualUrl = this.driver.getCurrentUrl();
        boolean isMesgDisplayed = this.driver.findElement(By.cssSelector("#flash")).isDisplayed();
        this.softAssert.assertEquals(actualUrl, "https://practice.expandtesting.com/login");
        this.softAssert.assertEquals(isMesgDisplayed, true);
        this.softAssert.assertTrue(isMesgDisplayed);
        this.softAssert.assertAll();
    }
}
