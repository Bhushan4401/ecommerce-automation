package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ProductPage;
import utils.BaseTest;
import utils.ExcelReader;

public class ProductSearchTest extends BaseTest {

    /** Sheet "ProductData": Keyword | ExpectedResult (FOUND ya NOT_FOUND) */
    @DataProvider(name = "productData")
    public Object[][] productData() {
        return ExcelReader.getSheetData("ProductData");
    }

    @Test(groups = "regression", dataProvider = "productData",
            description = "TC_PROD_01 - Product search (data driven from Excel)")
    public void searchProduct(String keyword, String expectedResult) {
        ProductPage products = new ProductPage(driver).open().search(keyword);
        Assert.assertTrue(products.getHeading().equalsIgnoreCase("Searched Products"));
        if (expectedResult.equalsIgnoreCase("FOUND")) {
            Assert.assertTrue(products.getResultCount() > 0, "Expected results for: " + keyword);
        } else {
            Assert.assertEquals(products.getResultCount(), 0, "Expected no results for: " + keyword);
        }
    }

    @Test(groups = "regression", description = "TC_PROD_02 - Product details page shows name and price")
    public void productDetailsShowNameAndPrice() {
        ProductPage details = new ProductPage(driver).openDetails(1);
        Assert.assertFalse(details.getDetailsName().isEmpty(), "Product name should not be empty");
        Assert.assertTrue(details.getDetailsPrice().startsWith("Rs."), "Price should start with 'Rs.'");
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : ProductSearchTest.java
 * KIS KI HAI     : Test Class (Product search testing)
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/tests/ProductSearchTest.java
 * KYA KARTI HAI  : Keywords search karti hai (Excel se) aur product details page check karti hai
 * NOTE           : Naye keyword test karne ho to sirf testData.xlsx ki "ProductData" sheet me row add karo.
 */
