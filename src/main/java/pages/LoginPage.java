package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

/**
 * Page Object for the SauceDemo login page.
 * Rule of Page Object Model: this class knows HOW to interact with
 * the page (locators + actions). Test classes only say WHAT to do,
 * never how - that separation is the whole point of POM.
 */
public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void enterUsername(String username) {
        waitUtils.waitForVisible(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        waitUtils.waitForVisible(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        waitUtils.waitForClickable(loginButton).click();
    }

    public InventoryPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new InventoryPage(driver);
    }

    public String getErrorMessage() {
        return waitUtils.waitForVisible(errorMessage).getText();
    }

    public boolean isErrorDisplayed() {
        try {
            return waitUtils.waitForVisible(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
