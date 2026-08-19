package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

/**
 * Page Object for the product listing page shown after login.
 */
public class InventoryPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    private final By inventoryContainer = By.id("inventory_container");
    private final By addToCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartIcon = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public boolean isLoaded() {
        try {
            return waitUtils.waitForVisible(inventoryContainer).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void addBackpackToCart() {
        waitUtils.waitForClickable(addToCartBackpack).click();
    }

    public String getCartBadgeCount() {
        return waitUtils.waitForVisible(cartBadge).getText();
    }

    public CartPage goToCart() {
        waitUtils.waitForClickable(cartIcon).click();
        return new CartPage(driver);
    }
}
