package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By emailInput = By.cssSelector("[data-qa='login-email']");
    private final By passwordInput = By.cssSelector("[data-qa='login-password']");
    private final By loginButton = By.cssSelector("[data-qa='login-button']");
    private final By loginError = By.xpath("//p[contains(text(),'incorrect')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        openPath("/login");
        return this;
    }

    /** Email, password dalo aur login button dabao */
    public LoginPage login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
        return this;
    }

    public String getLoginError() {
        return textOf(loginError);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(loginButton);
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : LoginPage.java
 * KIS KI HAI     : Page Class (Login page)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/pages/LoginPage.java
 * KYA KARTI HAI  : Username/email, password dalne aur login button click karne ka code
 * NOTE           : LoginTest.java aur BaseTest.java isko use karti hain.
 */
