package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.BaseTest;
import utils.ExcelReader;

public class LoginTest extends BaseTest {

    /** Sheet "LoginData": Email | Password | ExpectedMessage */
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return ExcelReader.getSheetData("LoginData");
    }

    @Test(groups = "smoke", description = "TC_LOGIN_01 - Valid login shows 'Logged in as <name>'")
    public void validLogin() {
        HomePage home = loginAsUser();
        Assert.assertTrue(home.isLoggedIn(), "User should be logged in");
        Assert.assertTrue(home.getLoggedInText().contains(getUser().name), "Logged in user name mismatch");
    }

    @Test(groups = "regression", dataProvider = "loginData",
            description = "TC_LOGIN_02 - Invalid credentials show error (data driven from Excel)")
    public void invalidLogin(String email, String password, String expectedMessage) {
        // {USER_EMAIL} ka matlab: valid user ka email (wrong password test ke liye)
        String emailToUse = email.replace("{USER_EMAIL}", getUser().email);
        LoginPage login = new LoginPage(driver).open().login(emailToUse, password);
        Assert.assertEquals(login.getLoginError(), expectedMessage);
    }

    @Test(groups = "smoke", description = "TC_LOGIN_03 - Logout returns user to login page")
    public void logout() {
        HomePage home = loginAsUser();
        Assert.assertTrue(home.isLoggedIn());
        LoginPage login = home.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
        Assert.assertTrue(login.isLoginFormDisplayed(), "Login form should be visible after logout");
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : LoginTest.java
 * KIS KI HAI     : Test Class (Login testing)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/tests/LoginTest.java
 * KYA KARTI HAI  : Valid login, Invalid login (Excel ke data se, 3 combinations) aur Logout test karti hai
 * NOTE           : Invalid login ka data testData.xlsx ki "LoginData" sheet se aata hai.
 */
