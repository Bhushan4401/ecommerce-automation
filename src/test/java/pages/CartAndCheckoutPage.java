package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartAndCheckoutPage extends BasePage {

    // Cart
    private final By rows = By.cssSelector("#cart_info_table tbody tr");
    private final By deleteButton = By.cssSelector("a.cart_quantity_delete");
    private final By emptyCartMessage = By.id("empty_cart");
    private final By proceedToCheckoutButton = By.cssSelector("a.check_out");

    // Checkout
    private final By deliveryAddress = By.id("address_delivery");
    private final By commentBox = By.cssSelector("textarea[name='message']");
    private final By placeOrderButton = By.cssSelector("a[href='/payment']");

    // Payment
    private final By nameOnCard = By.cssSelector("[data-qa='name-on-card']");
    private final By cardNumber = By.cssSelector("[data-qa='card-number']");
    private final By cvc = By.cssSelector("[data-qa='cvc']");
    private final By expiryMonth = By.cssSelector("[data-qa='expiry-month']");
    private final By expiryYear = By.cssSelector("[data-qa='expiry-year']");
    private final By payButton = By.cssSelector("[data-qa='pay-button']");
    private final By orderPlaced = By.cssSelector("[data-qa='order-placed']");

    public CartAndCheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Cart ----------

    public CartAndCheckoutPage open() {
        openPath("/view_cart");
        return this;
    }

    public int getItemCount() {
        return driver.findElements(rows).size();
    }

    private WebElement row(int index) {
        return driver.findElements(rows).get(index);
    }

    public String getProductName(int index) {
        return row(index).findElement(By.cssSelector(".cart_description h4 a")).getText().trim();
    }

    public String getPrice(int index) {
        return row(index).findElement(By.cssSelector(".cart_price p")).getText().trim();
    }

    public String getQuantity(int index) {
        return row(index).findElement(By.cssSelector(".cart_quantity button")).getText().trim();
    }

    public String getTotal(int index) {
        return row(index).findElement(By.cssSelector(".cart_total p")).getText().trim();
    }

    /** Cart ke saare items hatao (taaki har test independent rahe) */
    public CartAndCheckoutPage clearCart() {
        open();
        int count;
        while ((count = getItemCount()) > 0) {
            final int before = count;
            click(deleteButton);
            wait.until(d -> d.findElements(rows).size() < before);
        }
        open();
        return this;
    }

    public boolean isCartEmpty() {
        return getItemCount() == 0 && isDisplayed(emptyCartMessage);
    }

    // ---------- Checkout ----------

    public CartAndCheckoutPage proceedToCheckout() {
        click(proceedToCheckoutButton);
        return this;
    }

    public boolean isAddressDisplayed() {
        return isDisplayed(deliveryAddress);
    }

    public CartAndCheckoutPage addComment(String comment) {
        type(commentBox, comment);
        return this;
    }

    public CartAndCheckoutPage placeOrder() {
        click(placeOrderButton);
        return this;
    }

    // ---------- Payment ----------

    public CartAndCheckoutPage payWithCard(String holderName, String number, String cvcCode,
                                           String month, String year) {
        type(nameOnCard, holderName);
        type(cardNumber, number);
        type(cvc, cvcCode);
        type(expiryMonth, month);
        type(expiryYear, year);
        click(payButton);
        return this;
    }

    public boolean isOrderPlaced() {
        return isDisplayed(orderPlaced) && textOf(orderPlaced).equalsIgnoreCase("Order Placed!");
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : CartAndCheckoutPage.java
 * KIS KI HAI     : Page Class (Cart, Checkout aur Payment)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/pages/CartAndCheckoutPage.java
 * KYA KARTI HAI  : Cart ka data padhna, item hatana, address check karna, comment dalna, payment karna, order confirm check karna
 * NOTE           : Practice site par koi bhi dummy card details chalti hain (real card kabhi mat dalna).
 */
