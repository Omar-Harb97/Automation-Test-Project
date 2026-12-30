package tests.login;

import base.BaseTest;
import pages.LoginPage2;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginClass2 extends BaseTest {

    LoginPage2 loginPage2;

    @BeforeMethod
    public void setUp() {

        driver.get("https://practice.expandtesting.com/login");

        loginPage2 = new LoginPage2(driver);
    }

    @Test
    public void LoginTest2() {

        loginPage2.ValidLogin2("practice", "SuperSecretPassword!");

        loginPage2.loginBtn2();

        loginPage2.CheckLogin2();
    }
}