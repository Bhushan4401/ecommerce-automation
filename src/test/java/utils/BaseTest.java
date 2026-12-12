package utils;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import pages.LoginPage;

public class BaseTest {

    protected WebDriver driver;
    private TestUser user;

    /** Har test se pehle browser open hota hai */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.get("browser").trim().toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");

        if (browser.equals("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            options.addArguments("--start-maximized", "--disable-notifications");
            if (headless) {
                options.addArguments("--headless=new", "--window-size=1920,1080");
            }
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            options.setPageLoadStrategy(PageLoadStrategy.EAGER); // ads ka intezaar nahi karega
            options.addArguments("--start-maximized", "--disable-notifications", "--disable-popup-blocking");
            if (headless) {
                options.addArguments("--headless=new", "--window-size=1920,1080",
                        "--no-sandbox", "--disable-dev-shm-usage");
            }
            driver = new ChromeDriver(options); // driver Selenium Manager khud download karta hai
        }
    }

    /** Har test ke baad browser close hota hai */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Test class ke baad test user delete ho jata hai */
    @AfterClass(alwaysRun = true)
    public void deleteTestUser() {
        if (user != null) {
            UserApi.deleteUser(user);
        }
    }

    /** Ek fresh user (API se) sirf tab banta hai jab test ko login chahiye */
    protected TestUser getUser() {
        if (user == null) {
            user = TestUser.random();
            Assert.assertTrue(UserApi.createUser(user), "Test user could not be created through the API");
        }
        return user;
    }

    protected HomePage loginAsUser() {
        TestUser u = getUser();
        new LoginPage(driver).open().login(u.email, u.password);
        return new HomePage(driver);
    }

    public WebDriver getDriver() {
        return driver;
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : BaseTest.java
 * KIS KI HAI     : Utility / Helper file (sab test classes iska use karti hain)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/BaseTest.java
 * KYA KARTI HAI  : Browser (Chrome/Edge) open aur close karti hai. Login ke liye ek naya test user bhi
 *                  banati hai aur kaam ke baad delete kar deti hai, isliye tumhe account banane ki zarurat nahi.
 * NOTE           : Browser config.properties se decide hota hai.
 */
