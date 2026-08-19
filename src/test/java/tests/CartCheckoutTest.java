package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.TestDataReader;

/**
 * Regression suite covering add-to-cart and checkout validation flows.
 * Each test logs in first (via LoginPage) since checkout depends on
 * an authenticated session - this mirrors a real end-to-end regression path.
 */
public class CartCheckoutTest extends BaseTest {

    private InventoryPage loginAsStandardUser() {
        LoginPage loginPage = new LoginPage(driver);
        String username = TestDataReader.getField("validLogin", "username");
        String password = TestDataReader.getField("validLogin", "password");
        return loginPage.loginAs(username, password);
    }

    @Test(description = "Adding an item to cart should update the cart badge count")
    public void addToCartShouldUpdateBadgeCount() {
        InventoryPage inventoryPage = loginAsStandardUser();

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1",
                "Cart badge did not update after adding an item");
    }

    @Test(description = "Completing checkout with valid info should show order confirmation")
    public void checkoutWithValidInfoShouldCompleteOrder() {
        InventoryPage inventoryPage = loginAsStandardUser();
        inventoryPage.addBackpackToCart();

        CartPage cartPage = inventoryPage.goToCart();
        Assert.assertTrue(cartPage.hasItems(), "Cart should contain the added item");

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.fillCheckoutInfo(
                TestDataReader.getField("checkoutInfo", "firstName"),
                TestDataReader.getField("checkoutInfo", "lastName"),
                TestDataReader.getField("checkoutInfo", "postalCode")
        );
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.getCompletionMessage().contains("Thank you"),
                "Order completion message was not shown");
    }

    @Test(description = "Checkout validation: missing postal code should show an error and block checkout")
    public void checkoutWithMissingPostalCodeShouldShowError() {
        InventoryPage inventoryPage = loginAsStandardUser();
        inventoryPage.addBackpackToCart();

        CartPage cartPage = inventoryPage.goToCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        checkoutPage.fillCheckoutInfo("Ahmad", "Tester", "");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
                "Expected validation error when postal code is missing");
    }
}
