# E-Commerce Web Application Testing (Manual + Automation)

End-to-end test automation for [automationexercise.com](https://automationexercise.com):
Login > Product Search > Add to Cart > Price Verification > Checkout > Payment > Logout.

## Tech Stack
Java 17 | Selenium WebDriver 4 | TestNG | Maven | Page Object Model | Apache POI (Excel data) | Extent Reports | GitHub Actions

## Framework Highlights
- Page Object Model (`BasePage` + 4 page classes)
- Data-driven testing: test data is read from `testData.xlsx` using Apache POI
- Config driven: URL, browser (Chrome/Edge), headless mode and timeouts in `config.properties`
- A fresh test user is created and deleted through the site API (no manual account setup)
- Smoke and Regression suites (`testng.xml`)
- Extent HTML report with automatic screenshot on failure

## Project Structure
```
ecommerce-automation
 ├── pom.xml
 ├── testng.xml
 └── src/test
     ├── java
     │   ├── pages   BasePage, LoginPage, HomePage, ProductPage, CartAndCheckoutPage
     │   ├── tests   LoginTest, ProductSearchTest, CartTest, EndToEndPurchaseTest
     │   └── utils   BaseTest, ConfigReader, ExcelReader, ScreenshotUtil,
     │               ExtentReportListener, TestUser, UserApi, PriceUtil
     └── resources   config.properties, testData.xlsx
```

## How to Run
Prerequisites: JDK 17, Maven, Chrome (or Edge)

```bash
mvn test                        # Smoke + Regression
mvn test -Dheadless=true        # without opening the browser
mvn test -Dbrowser=edge         # run on Edge
```
Report: `reports/ExtentReport.html` (failure screenshots in `reports/screenshots`)

## Author
Your Name | LinkedIn | Email
