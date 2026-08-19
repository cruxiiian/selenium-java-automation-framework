package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    private final By checkoutButton = By.id("checkout");
    private final By cartItem = By.className("cart_item");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public boolean hasItems() {
        return !driver.findElements(cartItem).isEmpty();
    }

    public CheckoutPage proceedToCheckout() {
        waitUtils.waitForClickable(checkoutButton).click();
        return new CheckoutPage(driver);
    }
}
