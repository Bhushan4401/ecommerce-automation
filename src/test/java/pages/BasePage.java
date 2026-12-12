package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
    }

    protected void openPath(String path) {
        driver.get(ConfigReader.get("base.url") + path);
        dismissConsent();
        removeAds();
    }

    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        // Site par ads aur layout shift ki wajah se normal click galat jagah lag sakta hai
        // (jaise Logout ki jagah "Video Tutorials"). JS click seedha isi element ko click karta hai.
        removeAds();
        jsClick(element);
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", element);
    }

    protected void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected String textOf(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Cookie consent popup (pehli visit par aata hai) */
    protected void dismissConsent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector(".fc-cta-consent")))
                    .click();
        } catch (Exception ignored) {
        }
    }

    protected void removeAds() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('iframe[id^=aswift], iframe[id^=google_ads], "
                            + "ins.adsbygoogle, .google-auto-placed').forEach(e => e.remove());");
        } catch (Exception ignored) {
        }
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : BasePage.java
 * KIS KI HAI     : Page Classes ka common helper (sab page classes isse extend hoti hain)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/pages/BasePage.java
 * KYA KARTI HAI  : click, type, wait, ads hatana, cookie popup band karna jaise common kaam
 * NOTE           : Isme koi change nahi karna.
 */
