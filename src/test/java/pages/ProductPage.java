package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    // Products list / search results
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By heading = By.cssSelector(".features_items .title");
    private final By productCards = By.cssSelector(".features_items .product-image-wrapper");

    // Product details page
    private final By detailsName = By.cssSelector(".product-information h2");
    private final By detailsPrice = By.cssSelector(".product-information span span");
    private final By quantityInput = By.id("quantity");
    private final By detailsAddToCart = By.cssSelector("button.cart");

    // "Added to cart" popup
    private final By cartModal = By.id("cartModal");
    private final By continueShoppingButton =
            By.xpath("//div[@id='cartModal']//button[normalize-space()='Continue Shopping']");
    private final By viewCartLink = By.xpath("//div[@id='cartModal']//a[@href='/view_cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage open() {
        openPath("/products");
        return this;
    }

    public ProductPage search(String keyword) {
        type(searchInput, keyword);
        click(searchButton);
        return this;
    }

    public String getHeading() {
        return textOf(heading);
    }

    public int getResultCount() {
        return driver.findElements(productCards).size();
    }

    private WebElement card(int index) {
        return driver.findElements(productCards).get(index);
    }

    public String getProductName(int index) {
        return card(index).findElement(By.cssSelector(".productinfo p")).getText().trim();
    }

    public String getProductPrice(int index) {
        return card(index).findElement(By.cssSelector(".productinfo h2")).getText().trim();
    }

    /** List me se index wala product cart me daalo (0 = pehla product) */
    public ProductPage addToCart(int index) {
        WebElement button = card(index).findElement(By.cssSelector(".productinfo a.add-to-cart"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", button);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartModal));
        return this;
    }

    public ProductPage continueShopping() {
        click(continueShoppingButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cartModal));
        return this;
    }

    public CartAndCheckoutPage viewCart() {
        click(viewCartLink);
        return new CartAndCheckoutPage(driver);
    }

    // ---------- Product details page ----------

    public ProductPage openDetails(int productId) {
        openPath("/product_details/" + productId);
        return this;
    }

    public String getDetailsName() {
        return textOf(detailsName);
    }

    public String getDetailsPrice() {
        return textOf(detailsPrice);
    }

    public ProductPage setQuantity(int quantity) {
        type(quantityInput, String.valueOf(quantity));
        return this;
    }

    public ProductPage addToCartFromDetails() {
        click(detailsAddToCart);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartModal));
        return this;
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : ProductPage.java
 * KIS KI HAI     : Page Class (Products, search results aur product details)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/pages/ProductPage.java
 * KYA KARTI HAI  : Product search, naam/price padhna, quantity set karna aur "Add to Cart" karne ka code
 * NOTE           : Cart me jaane ke liye viewCart() use hota hai, jo CartAndCheckoutPage return karta hai.
 */
