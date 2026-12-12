package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    private final By loggedInAs = By.xpath("//a[contains(text(),'Logged in as')]");
    private final By logoutLink = By.cssSelector("a[href='/logout']");
    private final By productsLink = By.cssSelector(".shop-menu a[href='/products']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        openPath("/");
        return this;
    }

    public boolean isLoggedIn() {
        return isDisplayed(loggedInAs);
    }

    public String getLoggedInText() {
        return textOf(loggedInAs);
    }

    /** Products page par jao aur keyword search karo */
    public ProductPage searchProduct(String keyword) {
        click(productsLink);
        return new ProductPage(driver).search(keyword);
    }

    public LoginPage logout() {
        click(logoutLink);
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : HomePage.java
 * KIS KI HAI     : Page Class (Home page / header)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/pages/HomePage.java
 * KYA KARTI HAI  : Login hua ya nahi check karna, product search karna, logout karna
 * NOTE           : Search karne par ProductPage return hota hai.
 */
