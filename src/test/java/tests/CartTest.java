package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartAndCheckoutPage;
import pages.ProductPage;
import utils.BaseTest;
import utils.PriceUtil;

public class CartTest extends BaseTest {

    @Test(groups = "regression", description = "TC_CART_01 - Add two products and verify totals")
    public void addMultipleProducts() {
        loginAsUser();
        new CartAndCheckoutPage(driver).clearCart();

        ProductPage products = new ProductPage(driver).open().search("Top");
        Assert.assertTrue(products.getResultCount() >= 2, "Need at least 2 products");
        String firstName = products.getProductName(0);
        String secondName = products.getProductName(1);

        CartAndCheckoutPage cart = products.addToCart(0).continueShopping().addToCart(1).viewCart();

        Assert.assertEquals(cart.getItemCount(), 2);
        Assert.assertEquals(cart.getProductName(0), firstName);
        Assert.assertEquals(cart.getProductName(1), secondName);
        for (int i = 0; i < 2; i++) {
            int expected = PriceUtil.toInt(cart.getPrice(i)) * Integer.parseInt(cart.getQuantity(i));
            Assert.assertEquals(PriceUtil.toInt(cart.getTotal(i)), expected, "Row total wrong for item " + i);
        }
    }

    @Test(groups = "regression", description = "TC_CART_02 - Quantity chosen on product page is reflected in cart")
    public void verifyQuantityAndTotal() {
        loginAsUser();
        new CartAndCheckoutPage(driver).clearCart();

        ProductPage details = new ProductPage(driver).openDetails(1);
        String price = details.getDetailsPrice();
        CartAndCheckoutPage cart = details.setQuantity(3).addToCartFromDetails().viewCart();

        Assert.assertEquals(cart.getQuantity(0), "3");
        Assert.assertEquals(PriceUtil.toInt(cart.getTotal(0)), PriceUtil.toInt(price) * 3);
    }

    @Test(groups = "regression", description = "TC_CART_03 - Remove product from cart shows empty cart")
    public void removeProductFromCart() {
        loginAsUser();
        CartAndCheckoutPage cart = new CartAndCheckoutPage(driver).clearCart();

        new ProductPage(driver).open().addToCart(0).viewCart();
        Assert.assertEquals(cart.open().getItemCount(), 1);

        cart.clearCart();
        Assert.assertTrue(cart.isCartEmpty(), "Cart should be empty after removing the item");
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : CartTest.java
 * KIS KI HAI     : Test Class (Cart testing)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/tests/CartTest.java
 * KYA KARTI HAI  : Do products add karna, quantity/total verify karna, aur item remove karke empty cart check karna
 * NOTE           : Har test se pehle cart clear hota hai, isliye tests ek dusre par depend nahi karte.
 */
