package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.asserts.SoftAssert;

public class LoginPage2 extends BasePage {

    SoftAssert softAssert = new SoftAssert();

    By usernameField = By.id("username");
    By passwordField = By.name("password");
    By loginByn = By.name("submit-login");

    public LoginPage2(WebDriver driver) {
        super(driver);
    }

    public void ValidLogin2(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
    }

    public void loginBtn2() {
        click(loginByn);
    }

    public void CheckLogin2() {

        String expectedUrl =
                "https://practice.expandtesting.com/secure";

        wait.until(ExpectedConditions.urlToBe(expectedUrl));

        String actualUrl = driver.getCurrentUrl();

        boolean isMsgDisplayed =
                find(By.cssSelector("#flash")).isDisplayed();

        softAssert.assertEquals(actualUrl, expectedUrl);
        softAssert.assertTrue(isMsgDisplayed);
        softAssert.assertAll();
    }
}