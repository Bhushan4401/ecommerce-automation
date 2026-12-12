package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartAndCheckoutPage;
import pages.HomePage;
import pages.ProductPage;
import utils.BaseTest;
import utils.ExcelReader;
import utils.PriceUtil;

public class EndToEndPurchaseTest extends BaseTest {

    /** Sheet "CheckoutData": NameOnCard | CardNumber | CVC | ExpiryMonth | ExpiryYear | OrderComment */
    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return ExcelReader.getSheetData("CheckoutData");
    }

    @Test(groups = "smoke", dataProvider = "checkoutData",
            description = "TC_E2E_01 - Login > Search > Add to Cart > Verify Price > Checkout > Payment > Logout")
    public void completePurchaseFlow(String cardName, String cardNumber, String cvc,
                                     String month, String year, String comment) {
        // 1. Login
        HomePage home = loginAsUser();
        Assert.assertTrue(home.isLoggedIn(), "Login failed");

        // 2. Purana cart saaf karo
        CartAndCheckoutPage cart = new CartAndCheckoutPage(driver).clearCart();

        // 3. Product search karo (Home page se)
        home.open();
        ProductPage products = home.searchProduct("Top");
        Assert.assertTrue(products.getResultCount() > 0, "No products found for 'Top'");
        String name = products.getProductName(0);
        String price = products.getProductPrice(0);

        // 4. Add to cart aur price verify karo
        cart = products.addToCart(0).viewCart();
        Assert.assertEquals(cart.getItemCount(), 1);
        Assert.assertEquals(cart.getProductName(0), name, "Product name mismatch in cart");
        Assert.assertEquals(cart.getPrice(0), price, "Price mismatch in cart");
        Assert.assertEquals(cart.getQuantity(0), "1");
        Assert.assertEquals(PriceUtil.toInt(cart.getTotal(0)), PriceUtil.toInt(price), "Total mismatch");

        // 5. Checkout
        cart.proceedToCheckout();
        Assert.assertTrue(cart.isAddressDisplayed(), "Delivery address should be displayed");
        cart.addComment(comment).placeOrder();

        // 6. Payment
        cart.payWithCard(cardName, cardNumber, cvc, month, year);
        Assert.assertTrue(cart.isOrderPlaced(), "'Order Placed!' confirmation not shown");

        // 7. Logout
        home.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), "User should land on login page");
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : EndToEndPurchaseTest.java
 * KIS KI HAI     : Test Class (poora purchase flow)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/tests/EndToEndPurchaseTest.java
 * KYA KARTI HAI  : Login > Product Search > Add to Cart > Price Verify > Checkout > Payment > Logout, sab ek saath test karti hai
 * NOTE           : Card details testData.xlsx ki "CheckoutData" sheet se aati hain (2 rows = test 2 baar chalega).
 */
