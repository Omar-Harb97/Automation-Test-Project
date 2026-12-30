package tests.registration;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage2;
import pages.RegisterPage2;
import support.TestData;

public class RegisterTestCases2 extends BaseTest {

    private final String username = TestData.username();
    private final String password = TestData.password();

    @Test
    public void register2() {

        driver.get("https://practice.expandtesting.com/register");

        RegisterPage2 registerPage = new RegisterPage2(driver);

        registerPage.insertusername(username, password, password);

        registerPage.registerationBtn();

        registerPage.CheckReg();
    }

    @Test(dependsOnMethods = "register2")
    public void LoginPage2() {

        driver.get("https://practice.expandtesting.com/login");

        LoginPage2 loginPage = new LoginPage2(driver);

        loginPage.ValidLogin2(username, password);

        loginPage.loginBtn2();

        loginPage.CheckLogin2();
    }
}