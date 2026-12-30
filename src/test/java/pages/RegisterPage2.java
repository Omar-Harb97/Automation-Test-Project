package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class RegisterPage2 {
    WebDriver driver;
    SoftAssert softAssert = new SoftAssert();
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By confirmationField = By.name("confirmPassword");
    By registerBtn = By.cssSelector("button[type='submit']");

    public RegisterPage2(WebDriver driver) {
        this.driver = driver;
    }


    public void insertusername(String username, String password, String confirmationField) {
        this.driver.findElement(this.usernameField).sendKeys(new CharSequence[]{username});
        this.driver.findElement(this.passwordField).sendKeys(new CharSequence[]{password});
        this.driver.findElement(this.confirmationField).sendKeys(new CharSequence[]{confirmationField});
    }

    public void registerationBtn() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(registerBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        wait.until(ExpectedConditions.elementToBeClickable(registerBtn)).click();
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
